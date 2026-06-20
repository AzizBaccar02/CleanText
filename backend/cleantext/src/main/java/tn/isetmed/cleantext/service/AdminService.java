package tn.isetmed.cleantext.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.isetmed.cleantext.dto.FlaggedMessageDto;
import tn.isetmed.cleantext.dto.ModerationStatsDto;
import tn.isetmed.cleantext.entity.Message;
import tn.isetmed.cleantext.entity.Conversation;
import tn.isetmed.cleantext.entity.ModerationStatus;
import tn.isetmed.cleantext.entity.User;
import tn.isetmed.cleantext.repository.MessageRepository;
import tn.isetmed.cleantext.repository.UserRepository;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    public ModerationStatsDto getModerationStats() {
        long total = messageRepository.count();
        long clean = messageRepository.countByCleanTrue();
        long toxic = messageRepository.countByCleanFalse();

        double ratio = (total == 0) ? 0.0 : (double) toxic / total;

        List<Message> flagged = messageRepository
                .findTop20ByCleanFalseOrderByCreatedAtDesc();

        List<FlaggedMessageDto> flaggedDtos = flagged.stream()
                .map(this::mapFlagged)
                .toList();

        return ModerationStatsDto.builder()
                .totalMessages(total)
                .cleanMessages(clean)
                .toxicMessages(toxic)
                .toxicRatio(ratio)
                .lastFlagged(flaggedDtos)
                .build();
    }

    public List<FlaggedMessageDto> getPendingFlaggedMEssages(){
        return messageRepository
                .findByCleanFalseAndModerationStatus(ModerationStatus.PENDING)
                .stream()
                .map(this::mapFlagged)
                .toList();
    }

    public void warnUser(Long messageId) {
        Message msg = messageRepository.findById(messageId)
                .orElseThrow();

        User sender = msg.getSender();
        sender.setWarningsCount(sender.getWarningsCount() + 1);
        userRepository.save(sender);

        msg.setModerationStatus(ModerationStatus.WARNED);
        messageRepository.save(msg);
    }

    public void blockUser(Long messageId) {
        Message msg = messageRepository.findById(messageId)
                .orElseThrow();

        User sender = msg.getSender();
        sender.setBlocked(true);
        userRepository.save(sender);

        msg.setModerationStatus(ModerationStatus.BLOCKED);
        messageRepository.save(msg);
    }

    private FlaggedMessageDto mapFlagged(Message m) {
        String context;

        if (m.getRoom() != null) {
            context = "Room: " + m.getRoom().getName();
        } else if (m.getConversation() != null) {
            var c = m.getConversation();
            var sender = m.getSender();
            var other = c.getUser1().getId().equals(sender.getId())
                    ? c.getUser2()
                    : c.getUser1();
            context = "DM with " + other.getUsername();
        } else {
            context = "N/A";
        }

        return FlaggedMessageDto.builder()
                .id(m.getId())
                .content(m.getContent())
                .cleanContent(m.getCleanContent())
                .flagReason(m.getFlagReason())
                .clean(false)  //  all messages in this list are flagged/toxic
                .senderUsername(m.getSender().getUsername())
                .context(context)
                .createdAt(
                        LocalDateTime.ofInstant(
                                m.getCreatedAt(),
                                ZoneId.systemDefault()
                        )
                )
                .build();
    }

}
