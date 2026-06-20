package tn.isetmed.cleantext.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.isetmed.cleantext.entity.Conversation;
import tn.isetmed.cleantext.entity.Message;
import tn.isetmed.cleantext.entity.ModerationStatus;
import tn.isetmed.cleantext.entity.Room;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    List<Message> findByRoomOrderByCreatedAtAsc(Room room);

    List<Message> findByConversationOrderByCreatedAtAsc(Conversation conversation);

    long countByCleanTrue();

    long countByCleanFalse();

    List<Message> findTop20ByCleanFalseOrderByCreatedAtDesc();

    List<Message> findByCleanFalseAndModerationStatus(ModerationStatus status);
}
