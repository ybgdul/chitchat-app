package com.ybgdul.chitchatx.chitchat_app.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ybgdul.chitchatx.chitchat_app.Entities.Message;
import com.ybgdul.chitchatx.chitchat_app.Utilities.Enums.MessageLifecycleEnum;

public interface MessageRepo extends JpaRepository<Message, Long>{
    
    public List<Message> findByRecipientAndStatusNot(String recipient, MessageLifecycleEnum status);
}
