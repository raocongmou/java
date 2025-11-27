package rao.congmou.websocket.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import rao.congmou.websocket.entity.MessageEntity;
import rao.congmou.websocket.service.MessageService;

import java.io.IOException;
import java.net.URI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ChatWebSocketHandler extends TextWebSocketHandler {

    private final MessageService messageService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    // userId -> session
    private static final Map<Integer, WebSocketSession> sessions = new ConcurrentHashMap<>();

    public ChatWebSocketHandler(MessageService messageService) {
        this.messageService = messageService;
    }

    // 连接建立，期望 URL: /ws/chat?userId=123
    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        Integer userId = extractUserId(session.getUri());
        if (userId == null) {
            session.close(CloseStatus.BAD_DATA.withReason("Missing userId"));
            return;
        }
        sessions.put(userId, session);
        System.out.println("User " + userId + " connected");
    }

    private Integer extractUserId(URI uri) {
        if (uri == null) return null;
        String query = uri.getQuery();
        if (query == null) return null;
        for (String kv : query.split("&")) {
            String[] parts = kv.split("=");
            if (parts.length == 2 && parts[0].equals("userId")) {
                try { return Integer.parseInt(parts[1]); } catch (NumberFormatException ignored) {}
            }
        }
        return null;
    }

    // 处理文本消息，消息格式 JSON -> MessageEntity（senderId, receiverId 可选, content）
    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String payload = message.getPayload();
        MessageEntity msg = objectMapper.readValue(payload, MessageEntity.class);

        // 基本校验
        if (msg.getSenderId() == null || msg.getContent() == null) {
            session.sendMessage(new TextMessage("Invalid message format"));
            return;
        }

        // 保存到 DB
        messageService.saveMessage(msg);

        // 发送：私聊或群聊
        if (msg.getReceiverId() != null) {
            WebSocketSession receiver = sessions.get(msg.getReceiverId());
            if (receiver != null && receiver.isOpen()) {
                receiver.sendMessage(new TextMessage(objectMapper.writeValueAsString(msg)));
            }
        } else {
            // 广播给所有在线
            sendMessageToAll(objectMapper.writeValueAsString(msg));
        }
    }

    // 管理员或 Controller 可以调用此方法广播简单文本（或 JSON）
    public void sendMessageToAll(String textOrJson) {
        TextMessage tm = new TextMessage(textOrJson);
        sessions.values().forEach(s -> {
            if (s.isOpen()) {
                try {
                    s.sendMessage(tm);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        // 移除 session（基于值删除）
        sessions.values().remove(session);
    }
}
