package rao.congmou.websocket.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Service;
import rao.congmou.websocket.entity.MessageEntity;
import rao.congmou.websocket.mapper.MessageMapper;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService {
    private final MessageMapper messageMapper;
    public MessageService(MessageMapper messageMapper) {
        this.messageMapper = messageMapper;
    }

    public void saveMessage(MessageEntity msg) {
        msg.setCreateTime(LocalDateTime.now());
        messageMapper.insert(msg);
    }

    // 获取和某人的私聊 + 群聊（receiverId NULL）示例：若 peerId 为 null 则返回群聊记录
    public List<MessageEntity> getHistory(Integer userId, Integer peerId) {
        QueryWrapper<MessageEntity> q = new QueryWrapper<>();
        if (peerId == null) {
            q.isNull("receiver_id");
        } else {
            // 双向私聊
            q.and(w -> w.eq("sender_id", userId).eq("receiver_id", peerId)
                    .or().eq("sender_id", peerId).eq("receiver_id", userId));
        }
        q.orderByAsc("create_time");
        return messageMapper.selectList(q);
    }

    public List<MessageEntity> getAll() {
        return messageMapper.selectList(new QueryWrapper<>());
    }
}
