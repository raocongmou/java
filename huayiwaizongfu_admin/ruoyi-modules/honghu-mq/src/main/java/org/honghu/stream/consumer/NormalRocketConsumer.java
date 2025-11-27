package org.honghu.stream.consumer;

import cn.hutool.core.lang.Console;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.common.message.MessageExt;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

/**
 * @author xsx   消费者
 * @date 2024/06/01 16:53
 **/
@Slf4j
@Component
@RocketMQMessageListener(topic = "xsx", consumerGroup = "honghu-consumer-group",selectorExpression = "tag1")
public class NormalRocketConsumer implements RocketMQListener<MessageExt> {

    @Override
    public void onMessage(MessageExt ext) {
        ThreadUtil.execAsync(() -> {
            Console.log(StrUtil.format("【消费者】接收消息：消息体 => {}, tag => {}", new String(ext.getBody()), ext.getTags()));
        });

    }

}
