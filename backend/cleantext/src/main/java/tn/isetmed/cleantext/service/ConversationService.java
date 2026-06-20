package tn.isetmed.cleantext.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import tn.isetmed.cleantext.dto.ConversationDto;
import tn.isetmed.cleantext.entity.Conversation;
import tn.isetmed.cleantext.entity.User;
import tn.isetmed.cleantext.repository.ConversationRepository;
import tn.isetmed.cleantext.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConversationService {

    private final ConversationRepository conversationRepository;
    private final UserRepository userRepository;
    private final UserService userService;

    public List<ConversationDto> getMyConversations() {
        User current = userService.getCurrentUserEntity();
        return conversationRepository.findByUser1OrUser2(current, current).stream()
                .map(this::mapToDto)
                .toList();
    }

    public ConversationDto getOrCreateConversationWith(Long otherUserId) {
        User current = userService.getCurrentUserEntity();
        User other = userRepository.findById(otherUserId).orElseThrow();

        // vérifier si conv existe déjà
        var existing = conversationRepository
                .findByUser1AndUser2(current, other)
                .or(() -> conversationRepository.findByUser2AndUser1(current, other));

        Conversation conv = existing.orElseGet(() -> {
            Conversation c = Conversation.builder()
                    .user1(current)
                    .user2(other)
                    .build();
            return conversationRepository.save(c);
        });

        return mapToDto(conv);
    }

    public Conversation getById(Long id) {
        return conversationRepository.findById(id).orElseThrow();
    }

    private ConversationDto mapToDto(Conversation c) {
        return ConversationDto.builder()
                .id(c.getId())
                .user1Id(c.getUser1().getId())
                .user1Username(c.getUser1().getUsername())
                .user2Id(c.getUser2().getId())
                .user2Username(c.getUser2().getUsername())
                .build();
    }
}
