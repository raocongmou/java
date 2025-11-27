//package rao.congmou.websocket.service;
//
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import org.springframework.stereotype.Service;
//import rao.congmou.websocket.entity.MessageEntity;
//import rao.congmou.websocket.mapper.MessageMapper;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Service
//public class MessageService {
//    private final MessageMapper messageMapper;
//
//    public MessageService(MessageMapper messageMapper) {
//        this.messageMapper = messageMapper;
//    }
//
//    public void saveMessage(MessageEntity msg) {
//        msg.setCreateTime(LocalDateTime.now());
//        messageMapper.insert(msg);
//    }
//
//    public List<MessageEntity> getHistory(Integer userId, Integer peerId) {
//        return messageMapper.selectList(
//                new QueryWrapper<MessageEntity>()
//                        .and(q -> q.eq("receiver_id", peerId).or().isNull("receiver_id"))
//                        .and(q -> q.eq("sender_id", userId).or().eq("receiver_id", userId))
//                        .orderByAsc("create_time")
//        );
//    }
//}

package rao.congmou.websocket.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Service;
import rao.congmou.websocket.entity.MessageEntity;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService {
//    private final MessageMapper messageMapper;
//
//    public MessageService(MessageMapper messageMapper) {
//        this.messageMapper = messageMapper;
//    }
//
//    public void saveMessage(MessageEntity msg) {
//        msg.setCreateTime(LocalDateTime.now());
//        messageMapper.insert(msg);
//    }
//
//    public List<MessageEntity> getAllMessages() {
//        return messageMapper.selectList(new QueryWrapper<>());
//    }
}
