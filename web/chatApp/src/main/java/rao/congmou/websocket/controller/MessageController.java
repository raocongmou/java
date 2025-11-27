package rao.congmou.websocket.controller;

import org.springframework.web.bind.annotation.*;
import rao.congmou.websocket.entity.MessageEntity;
import rao.congmou.websocket.handler.ChatWebSocketHandler;
import rao.congmou.websocket.service.MessageService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/messages")
public class MessageController {
    private final ChatWebSocketHandler handler;
    private final MessageService messageService;

    public MessageController(ChatWebSocketHandler handler, MessageService messageService) {
        this.handler = handler;
        this.messageService = messageService;
    }

    // 管理员广播（示例）
    @GetMapping("/broadcast")
    public Map<String,String> broadcast(@RequestParam String text) {
        handler.sendMessageToAll("【管理员广播】 " + text);
        return Map.of("status","ok");
    }

    // 查询历史消息： /api/messages/history?userId=1&peerId=2    peerId 可为空（群聊）
    @GetMapping("/history")
    public List<MessageEntity> history(@RequestParam Integer userId, @RequestParam(required=false) Integer peerId){
        return messageService.getHistory(userId, peerId);
    }
}
