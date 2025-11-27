package rao.congmou.websocket.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("message")
public class MessageEntity {
    private Integer id;
    private Integer senderId;
    private Integer receiverId; // null = 群聊
    private String content;
    private LocalDateTime createTime;
}
