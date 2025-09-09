package com.example.chatService.chat;

import lombok.*;
import org.apache.kafka.common.protocol.types.Field;

import java.awt.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatMessage {
    private String content;
    private String sender;
    private MessageType type;
}
