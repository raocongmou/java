package rao.congmou.websocket.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import rao.congmou.websocket.entity.MessageEntity;

@Mapper
public interface MessageMapper extends BaseMapper<MessageEntity> {}
