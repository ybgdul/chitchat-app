package com.ybgdul.chitchatx.chitchat_app.Entities;

import java.time.LocalDateTime;

import com.ybgdul.chitchatx.chitchat_app.Utilities.Enums.MessageLifecycleEnum;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="messages")
@Getter
@Setter
@NoArgsConstructor
public class Message {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private String sender;
    private String recipient;
    private String content;

    @Enumerated(EnumType.STRING)
    private MessageLifecycleEnum status;

    private LocalDateTime sentAt;
    private LocalDateTime deliveredAt;
    private LocalDateTime readAt;


    public Message(String sender, String recipient, String content, LocalDateTime sentAt, MessageLifecycleEnum status) { 
        this.sender= sender;
        this.recipient = recipient;
        this.content = content;
        this.sentAt = sentAt;
        this.status = status;
    }
}
