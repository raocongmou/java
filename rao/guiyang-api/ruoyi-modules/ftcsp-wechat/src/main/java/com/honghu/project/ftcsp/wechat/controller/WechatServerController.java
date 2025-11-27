package com.honghu.project.ftcsp.wechat.controller;

import com.honghu.project.ftcsp.wechat.config.WechatConfig;
import com.honghu.project.ftcsp.wechat.model.xml.WxMpXmlMessage;
import com.honghu.project.ftcsp.wechat.model.xml.WxMpXmlOutMessage;
import com.honghu.project.ftcsp.wechat.service.WechatServerService;
import com.honghu.project.ftcsp.wechat.util.WechatCheckUtil;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.io.PrintWriter;

@RestController
@RequestMapping("/wechatServer/{appId}")
public class WechatServerController {
    private final static Logger logger = LoggerFactory.getLogger(WechatServerController.class);

    private final WechatConfig wechatConfig;
    private final WechatServerService wechatServerService;

    public WechatServerController(WechatConfig wechatConfig, WechatServerService wechatServerService) {
        this.wechatConfig = wechatConfig;
        this.wechatServerService = wechatServerService;
    }


    @GetMapping(produces = "text/plain;charset=utf-8")
    public void token(@PathVariable(value = "appId") String appId,
                      @RequestParam(name = "signature", required = false) String signature,
                      @RequestParam(name = "timestamp", required = false) String timestamp,
                      @RequestParam(name = "nonce", required = false) String nonce,
                      @RequestParam(name = "echostr", required = false) String echostr,
                      HttpServletResponse response) {
        if (StringUtils.isAnyBlank(signature, timestamp, nonce, echostr)) {
            throw new IllegalArgumentException("请求参数非法，请核实!");
        }
        logger.info("\n接收到来自微信服务器的认证消息：[{},{}, {}, {}]", signature,
            timestamp, nonce, echostr);
        PrintWriter out = null;
        try {
            String token = wechatConfig.getWechatAppHostToken();
            out = response.getWriter();
            boolean result = WechatCheckUtil.checkSignature(signature, timestamp, nonce, token);
            if (result) {
                out.write(echostr);
            }
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
        } finally {
            out.close();
        }
    }


    @PostMapping(produces = "application/xml; charset=UTF-8")
    public @ResponseBody
    String post(@PathVariable(value = "appId") String appId,
                @RequestBody String requestBody,
                @RequestParam("signature") String signature,
                @RequestParam("timestamp") String timestamp,
                @RequestParam("nonce") String nonce,
                @RequestParam("openid") String openid,
                @RequestParam(name = "encrypt_type", required = false) String encType,
                @RequestParam(name = "msg_signature", required = false) String msgSignature) {
        String token = wechatConfig.getWechatAppHostToken();

        if (!WechatCheckUtil.checkSignature(signature, timestamp, nonce, token)) {
            logger.info("非法请求,不作处理！");
            throw new IllegalArgumentException("非法请求，可能属于伪造的请求！");
        }

        WxMpXmlMessage inMessage = WxMpXmlMessage.fromXml(requestBody);
        logger.info("\n接收微信请求：[openid=[{}], [signature=[{}], encType=[{}], msgSignature=[{}],"
                + " timestamp=[{}], nonce=[{}], requestBody=[\n{}\n] ",
            openid, signature, encType, msgSignature, timestamp, nonce, requestBody);
        WxMpXmlOutMessage sReturn = wechatServerService.handle(appId, inMessage);
        if (sReturn == null) {
            return "";
        }
        logger.info("返回内容={}", sReturn.toString());
        return sReturn.toXml();
    }
}
