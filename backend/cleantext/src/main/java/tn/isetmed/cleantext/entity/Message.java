package tn.isetmed.cleantext.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String content;        // texte original

    @Column(length = 1000)
    private String cleanContent;   // texte filtré

    private boolean clean;         // true = OK, false = insultes

    private String flagReason;     // ex: "BAD_WORD"

    private boolean voice;         // true = message vocal

    private String audioUrl;       //Url du fichier audioo

    private Instant createdAt;

    @Enumerated(EnumType.STRING)
    private ModerationStatus moderationStatus;

    @ManyToOne(optional = false)
    private User sender;

    // soit room, soit conversation (un seul non-null)
    @ManyToOne
    private Room room;

    @ManyToOne
    private Conversation conversation;

    @PrePersist
    public void prePersist() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
    }
}
