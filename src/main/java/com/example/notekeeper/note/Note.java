package com.example.notekeeper.note;

import java.time.LocalDateTime;
import java.util.UUID;

import org.apache.logging.log4j.internal.annotation.SuppressFBWarnings;

import com.example.notekeeper.user.User;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "notes")
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    @SuppressFBWarnings(value = { "EI_EXPOSE_REP",
            "EI_EXPOSE_REP2" }, justification = "Entity field, controlled by JPA")
    private User owner;

    @Column(name = "message", nullable = false)
    private String message;

    @Column(name = "created_time", nullable = false)
    private LocalDateTime createdTime = LocalDateTime.now();

    public Note() {
    }
}
