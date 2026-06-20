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
public class MessageDto {

    private Long id;
    private String content;
    private String cleanContent;
    private boolean clean;
    private String flagReason;
    private Instant createdAt;
    private Long senderId;
    private String senderUsername;

    private boolean voice;
    private String audioUrl;
}
