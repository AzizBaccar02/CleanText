package tn.isetmed.cleantext.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tn.isetmed.cleantext.dto.AuthResponse;
import tn.isetmed.cleantext.dto.LoginRequest;
import tn.isetmed.cleantext.dto.RegisterRequest;
import tn.isetmed.cleantext.dto.UserDto;
import tn.isetmed.cleantext.entity.Role;
import tn.isetmed.cleantext.entity.User;
import tn.isetmed.cleantext.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER) // pour l'exam on force USER
                .build();

        userRepository.save(user);

        String token = jwtService.generateToken(user);

        UserDto userDto = UserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .role(user.getRole().name())
                .createdAt(user.getCreatedAt())
                .build();

        return new AuthResponse(token, userDto);
    }

    public AuthResponse login(LoginRequest request) {
        var authToken = new UsernamePasswordAuthenticationToken(
                request.getUsername(),
                request.getPassword()
        );
        authenticationManager.authenticate(authToken);

        var user = userRepository.findByUsername(request.getUsername())
                .orElseThrow();

        if (user.isBlocked()) {
            throw new RuntimeException("User is blocked by admin");
        }

        String token = jwtService.generateToken(user);

        UserDto userDto = UserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .role(user.getRole().name())
                .createdAt(user.getCreatedAt())
                .build();

        return new AuthResponse(token, userDto);
    }
}
