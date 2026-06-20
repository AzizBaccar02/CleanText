package tn.isetmed.cleantext.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ModerationStatsDto {
    private long totalMessages;
    private long cleanMessages;
    private long toxicMessages;
    private double toxicRatio;
    private List<FlaggedMessageDto> lastFlagged;
}
