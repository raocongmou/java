package rao.congmou.websocket.controller;

import org.apache.log4j.Logger;
import org.springframework.web.bind.annotation.*;
import rao.congmou.websocket.handler.ChatWebSocketHandler;

@RestController
@RequestMapping("/websocket/message")
public class MessageController {

    private static final Logger logger = Logger.getLogger(MessageController.class);
    private final ChatWebSocketHandler handler;

    public MessageController(ChatWebSocketHandler handler) {
        this.handler = handler;
    }

    @GetMapping("/send")
    public String send(@RequestParam String msg) {
        handler.sendMessageToAll("【管理员广播】" + msg);
        logger.info(msg);
        return "消息已发送：" + msg;
    }
}
