package org.example.grusanin.entities;

import jakarta.persistence.*;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "support_tickets")
@Getter
@Setter
@NoArgsConstructor
public class SupportTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",  nullable = false)
    private User user;

    @Column(nullable = false)
    @NotBlank(message = "Тема не может быть пустой")
    private String title;

    @Column(columnDefinition = "TEXT",  nullable = false)
    @NotBlank(message = "Сообщение не может быть пустым")
    private String message;

    private LocalDateTime createdAt = LocalDateTime.now();

}
