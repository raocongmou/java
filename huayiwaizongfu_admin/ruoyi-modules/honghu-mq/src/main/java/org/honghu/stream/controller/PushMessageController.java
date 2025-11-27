package org.honghu.stream.controller;

import cn.hutool.json.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.domain.R;
import org.honghu.stream.producer.NormalRocketProducer;
import org.honghu.stream.producer.TransactionRocketProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author xsx  测试请求url前面要加 /honghumq
 */
@Slf4j
@RestController
@RequestMapping
public class PushMessageController {

    @Autowired
    private NormalRocketProducer normalRocketProducer;
    @Autowired
    private TransactionRocketProducer transactionRocketProducer;


    /**
     * rocketmq 发送消息
     * 需要手动创建相关的Topic和group
     */
    @GetMapping("/rocket/send")
    public R<Void> rocketSend(@RequestParam String msg) {
        normalRocketProducer.sendMessage(msg);
        return R.ok(msg);
    }

    @PostMapping("/rocket/sendjson")
    public R<Void> rocketSendJson(@RequestBody JSONObject msg) {
        normalRocketProducer.sendJsonMessage(msg);
        return R.ok();
    }

    /**
     * rocketmq 事务消息
     */
    @GetMapping("/rocket/transaction")
    public void rocketTransaction() {
        transactionRocketProducer.sendTransactionMessage();
    }

}
