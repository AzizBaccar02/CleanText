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
public class RoomDto {

    private Long id;
    private String name;
    private Long createdById;
    private String createdByUsername;
    private Instant createdAt;
}
