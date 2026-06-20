package tn.isetmed.cleantext.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class ConversationDto {

    private Long id;
    private Long user1Id;
    private String user1Username;
    private Long user2Id;
    private String user2Username;
}
