package com.honghu.project.ftcsp.wechat.service;

import cn.hutool.core.util.StrUtil;
import com.honghu.project.ftcsp.wechat.model.xml.WxMpXmlMessage;
import com.honghu.project.ftcsp.wechat.model.xml.WxMpXmlOutMessage;
import org.springframework.stereotype.Service;

import static com.honghu.project.ftcsp.wechat.model.constant.WechatEvent.*;

@Service
public class WechatServerService {

    private final WechatQrCodeService wechatQrCodeService;

    public WechatServerService(WechatQrCodeService wechatQrCodeService) {
        this.wechatQrCodeService = wechatQrCodeService;
    }

    public WxMpXmlOutMessage handle(String appId, WxMpXmlMessage inMessage) {
        String event = inMessage.getEvent();
        if (EVENT_TEMPLATESENDJOBFINISH.equals(event)) {
            //handleMsgFinish(appId, inMessage);
        } else if (EVENT_SUBSCRIBE.equals(event)) {
            //handleUserSubscribe(appId, inMessage);
        } else if (EVENT_UN_SUBSCRIBE.equals(event)) {
//            handleUserUnSubscribe(appId, inMessage);
        } else if (EVENT_SCAN.equals(event)) {
//            handleUserScan(appId, inMessage);
        }
        String ticket = inMessage.getTicket();
        if (!StrUtil.isEmpty(ticket)) {
            return wechatQrCodeService.bindUser(appId, inMessage);
        }
        String msgType = inMessage.getMsgType();
        if (MSG_TYPE_TEXT.equals(msgType)) {
//            return handleUserText(appId, inMessage);
        }
        return null;
    }
}
