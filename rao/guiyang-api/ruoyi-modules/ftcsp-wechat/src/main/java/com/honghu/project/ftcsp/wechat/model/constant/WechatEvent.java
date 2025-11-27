package com.honghu.project.ftcsp.wechat.model.constant;

public class WechatEvent {
    /**
     * 关注事件
     */
    public static final String EVENT_SUBSCRIBE = "subscribe";
    /**
     * 取消关注事件
     */
    public static final String EVENT_UN_SUBSCRIBE = "unsubscribe";
    /**
     * 模板消息推送完成事件
     */
    public static final String EVENT_TEMPLATESENDJOBFINISH = "TEMPLATESENDJOBFINISH";

    public static final String EVENT_SCAN = "SCAN";
    /**
     * 消息
     */
    public static final String MSG_TYPE_TEXT = "text";
    /**
     * 绑定
     */
    public static final String MSG_TYPE_TEXT_VALUE_BIND_MP = "绑定小程序";

}
