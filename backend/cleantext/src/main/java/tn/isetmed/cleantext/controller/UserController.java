package tn.isetmed.cleantext.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import tn.isetmed.cleantext.dto.UserDto;
import tn.isetmed.cleantext.entity.User;
import tn.isetmed.cleantext.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public UserDto me(@AuthenticationPrincipal UserDetails springUser) {
        User current = userService.getCurrentUserEntity();
        return userService.mapToDto(current);
    }

    @GetMapping
    public List<UserDto> listUsers() {
        return userService.getAllUsersExceptCurrent();
    }
}
