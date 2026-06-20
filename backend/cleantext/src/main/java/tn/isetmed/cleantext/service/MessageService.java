package tn.isetmed.cleantext.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import tn.isetmed.cleantext.dto.MessageDto;
import tn.isetmed.cleantext.dto.SendMessageRequest;
import tn.isetmed.cleantext.entity.*;
import tn.isetmed.cleantext.repository.MessageRepository;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageService {

    private final MessageRepository messageRepository;
    private final UserService userService;
    private final ContentFilterService contentFilterService;
    private final VoiceStorageService voiceStorageService;


    public List<MessageDto> getMessagesByRoom(Room room) {
        return messageRepository.findByRoomOrderByCreatedAtAsc(room).stream()
                .map(this::mapToDto)
                .toList();
    }

    public List<MessageDto> getMessagesByConversation(Conversation conv) {
        return messageRepository.findByConversationOrderByCreatedAtAsc(conv).stream()
                .map(this::mapToDto)
                .toList();
    }

    public MessageDto sendMessageToRoom(Room room, SendMessageRequest req) {
        User sender = userService.getCurrentUserEntity();
        var result = contentFilterService.filter(req.getContent());
        var filter = contentFilterService.filter(req.getContent());

        Message msg = Message.builder()
                .content(req.getContent())
                .cleanContent(result.cleanText())
                .clean(result.clean())
                .flagReason(result.reason())
                .sender(sender)
                .room(room)
                .voice(false)
                .audioUrl(null)
                .moderationStatus(
                        filter.clean()
                        ? ModerationStatus.APPROVED : ModerationStatus.PENDING
                )
                .build();

        messageRepository.save(msg);
        return mapToDto(msg);
    }

    public MessageDto sendMessageToConversation(Conversation conv, SendMessageRequest req) {
        User sender = userService.getCurrentUserEntity();
        var result = contentFilterService.filter(req.getContent());
        var filter = contentFilterService.filter(req.getContent());

        Message msg = Message.builder()
                .content(req.getContent())
                .cleanContent(result.cleanText())
                .clean(result.clean())
                .flagReason(result.reason())
                .sender(sender)
                .conversation(conv)
                .voice(false)
                .audioUrl(null)
                .moderationStatus(
                        filter.clean()
                        ? ModerationStatus.APPROVED : ModerationStatus.PENDING
                )
                .build();

        messageRepository.save(msg);
        return mapToDto(msg);
    }

    /////////////// VOICE MESSAGES //////////////
    public MessageDto sendVoiceMessageToRoom(Room room, MultipartFile file) throws IOException {
        User sender = userService.getCurrentUserEntity();
        String audioUrl = voiceStorageService.saveVoiceFile(file);

        Message msg = Message.builder()
                .content("[voice message]")
                .cleanContent("[voice message]")
                .clean(true)
                .flagReason(null)
                .sender(sender)
                .room(room)
                .voice(true)
                .audioUrl(audioUrl)
                .moderationStatus(ModerationStatus.APPROVED)
                .build();

        messageRepository.save(msg);
        return mapToDto(msg);
    }

    public MessageDto sendVoiceMessageToConversation(Conversation conv, MultipartFile file) throws IOException{
        User sender = userService.getCurrentUserEntity();
        String audioUrl = voiceStorageService.saveVoiceFile(file);

        Message msg = Message.builder()
                .content("[voice message]")
                .cleanContent("[voice message]")
                .clean(true)
                .flagReason(null)
                .sender(sender)
                .conversation(conv)
                .voice(true)
                .audioUrl(audioUrl)
                .moderationStatus(ModerationStatus.APPROVED)
                .build();

        messageRepository.save(msg);
        return mapToDto(msg);
    }

    private MessageDto mapToDto(Message m) {
        Long senderId = null;
        String senderUsername = null;

        if (m.getSender() != null) {
            senderId = m.getSender().getId();
            senderUsername = m.getSender().getUsername();
        }
        return MessageDto.builder()
                .id(m.getId())
                .content(m.getContent())
                .cleanContent(m.getCleanContent())
                .clean(m.isClean())
                .flagReason(m.getFlagReason())
                .createdAt(m.getCreatedAt())
                .senderId(m.getSender().getId())
                .senderUsername(m.getSender().getUsername())
                .voice(m.isVoice())
                .audioUrl(m.getAudioUrl())
                .build();
    }
}
