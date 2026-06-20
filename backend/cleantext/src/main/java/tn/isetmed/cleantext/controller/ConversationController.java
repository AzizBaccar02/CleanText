package tn.isetmed.cleantext.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.isetmed.cleantext.dto.ConversationDto;
import tn.isetmed.cleantext.service.ConversationService;

import java.util.List;

@RestController
@RequestMapping("/api/conversations")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ConversationController {

    private final ConversationService conversationService;

    @GetMapping
    public List<ConversationDto> myConversations() {
        return conversationService.getMyConversations();
    }

    @PostMapping("/with/{otherUserId}")
    public ConversationDto createOrGet(@PathVariable Long otherUserId) {
        return conversationService.getOrCreateConversationWith(otherUserId);
    }

}
