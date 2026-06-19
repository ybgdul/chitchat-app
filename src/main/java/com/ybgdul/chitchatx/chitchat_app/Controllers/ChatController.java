package com.ybgdul.chitchatx.chitchat_app.Controllers;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.ybgdul.chitchatx.chitchat_app.Components.UserSessionsRegistry;
import com.ybgdul.chitchatx.chitchat_app.Entities.Message;
import com.ybgdul.chitchatx.chitchat_app.Repositories.MessageRepo;
import com.ybgdul.chitchatx.chitchat_app.Utilities.DTOs.ChatPayloadDto;
import com.ybgdul.chitchatx.chitchat_app.Utilities.DTOs.MessageDto;
import com.ybgdul.chitchatx.chitchat_app.Utilities.DTOs.ReadReceiptDto;
import com.ybgdul.chitchatx.chitchat_app.Utilities.Enums.MessageLifecycleEnum;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ChatController {
    
    private final SimpMessagingTemplate messagingTemplate;
    private final MessageRepo messageRepo;
    private final UserSessionsRegistry sessionRegistry;

    @MessageMapping("/chat.send")
    public void send(MessageDto message, Principal principal) { 
        if(principal == null) throw new IllegalStateException("User must be authenticated");

        Message toPersist = new Message(principal.getName(), message.recipient(), message.content(), LocalDateTime.now(), MessageLifecycleEnum.SENT);

        if(sessionRegistry.isOnline(principal.getName())) { 
            messageRepo.save(toPersist);
            messagingTemplate.convertAndSendToUser(message.recipient(), "/queue/messages", new ChatPayloadDto(principal.getName(), message.content()));
        } else { 
            toPersist.setStatus(MessageLifecycleEnum.DELIVERED);
            messageRepo.save(toPersist);
        }
    }

    @MessageMapping("/chat.read")
    public void markAsRead(ReadReceiptDto receipt, Principal principal) { 
        Message msg = messageRepo.findById(receipt.messageId()).orElseThrow(() -> new RuntimeException("Message not found"));

        if(!msg.getRecipient().equals(principal.getName())) { 
            throw new RuntimeException("Message doesn't belong to the recipient");
        }
        msg.setStatus(MessageLifecycleEnum.READ);
        msg.setReadAt(LocalDateTime.now());

        messageRepo.save(msg);

        messagingTemplate.convertAndSendToUser(receipt.username(), "/queue/read-receipts", receipt.messageId());
    }

    @MessageMapping("/chat.sync")
    public void sync(Principal principal) { 
        List<Message> messages = messageRepo.findByRecipientAndStatusNot(principal.getName(), MessageLifecycleEnum.READ);

        messagingTemplate.convertAndSendToUser(principal.getName(), "/queue/sync", messages);
    }
}
