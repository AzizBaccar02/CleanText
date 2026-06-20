package tn.isetmed.cleantext.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FlaggedMessageDto {
    private Long id;
    private String content;
    private String cleanContent;
    private String flagReason;
    private boolean clean;
    private String senderUsername;
    private String context;
    private Long senderId;
    private LocalDateTime createdAt;
}
