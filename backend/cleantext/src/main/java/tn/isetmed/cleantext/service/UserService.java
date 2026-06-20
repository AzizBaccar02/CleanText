package tn.isetmed.cleantext.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import tn.isetmed.cleantext.dto.UserDto;
import tn.isetmed.cleantext.entity.User;
import tn.isetmed.cleantext.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User getCurrentUserEntity() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return userRepository.findByUsername(username).orElseThrow();
    }

    public UserDto mapToDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .role(user.getRole().name())
                .createdAt(user.getCreatedAt())
                .build();
    }

    public List<UserDto> getAllUsersExceptCurrent() {
        User current = getCurrentUserEntity();
        return userRepository.findAll().stream()
                .filter(u -> !u.getId().equals(current.getId()))
                .map(this::mapToDto)
                .toList();
    }
}
