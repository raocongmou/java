package rao.congmou.websocket.handler;

import com.alibaba.fastjson.JSON;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import rao.congmou.websocket.entity.MessageEntity;
import rao.congmou.websocket.service.MessageService;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ChatWebSocketHandler extends TextWebSocketHandler {

    private final MessageService messageService;
    private static final Map<Integer, WebSocketSession> sessions = new ConcurrentHashMap<>();

    public ChatWebSocketHandler(MessageService messageService) {
        this.messageService = messageService;
    }

    // 用户连接时添加 session
    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        Integer userId = Integer.parseInt(session.getUri().getQuery().split("=")[1]);
        sessions.put(userId, session);
        System.out.println("User " + userId + " connected");
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        MessageEntity msg = JSON.parseObject(message.getPayload(), MessageEntity.class);
//        messageService.saveMessage(msg);

        if (msg.getReceiverId() != null) { // 私聊
            WebSocketSession receiver = sessions.get(msg.getReceiverId());
            if (receiver != null && receiver.isOpen()) {
                receiver.sendMessage(new TextMessage(message.getPayload()));
            }
        } else { // 广播
            sendMessageToAll(msg.getContent());
        }
    }

    public void sendMessageToAll(String msg) {
        TextMessage textMessage = new TextMessage(msg);
        sessions.values().forEach(session -> {
            if (session.isOpen()) {
                try {
                    session.sendMessage(textMessage);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        sessions.values().remove(session);
    }
}
