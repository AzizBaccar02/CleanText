package tn.isetmed.cleantext.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.isetmed.cleantext.entity.Conversation;
import tn.isetmed.cleantext.entity.User;

import java.util.List;
import java.util.Optional;

public interface ConversationRepository extends JpaRepository<Conversation, Long> {

    Optional<Conversation> findByUser1AndUser2(User user1, User user2);

    Optional<Conversation> findByUser2AndUser1(User user2, User user1);

    List<Conversation> findByUser1OrUser2(User user1, User user2);
}
