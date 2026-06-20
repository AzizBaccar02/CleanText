package tn.isetmed.cleantext.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class UserDto {

    private Long id;
    private String username;
    private String role;
    private Instant createdAt;
}
