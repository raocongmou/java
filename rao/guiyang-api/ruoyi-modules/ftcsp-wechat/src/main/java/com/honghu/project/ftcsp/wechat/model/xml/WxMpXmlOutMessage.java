package com.honghu.project.ftcsp.wechat.model.xml;


import com.honghu.project.ftcsp.wechat.model.xml.outxml.ImageBuilder;
import com.honghu.project.ftcsp.wechat.model.xml.outxml.MusicBuilder;
import com.honghu.project.ftcsp.wechat.model.xml.outxml.NewsBuilder;
import com.honghu.project.ftcsp.wechat.model.xml.outxml.TextBuilder;
import com.honghu.project.ftcsp.wechat.model.xml.util.XStreamCDataConverter;
import com.honghu.project.ftcsp.wechat.model.xml.util.XStreamTransformer;
import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamConverter;

import java.io.Serializable;

/**
 * @Author: wizard
 * @Time: 2019/11/26 13:38
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */

@XStreamAlias("xml")
public abstract class WxMpXmlOutMessage implements Serializable {
    private static final long serialVersionUID = -381382011286216263L;
    @XStreamAlias("ToUserName")
    @XStreamConverter(XStreamCDataConverter.class)
    protected String toUserName;
    @XStreamAlias("FromUserName")
    @XStreamConverter(XStreamCDataConverter.class)
    protected String fromUserName;
    @XStreamAlias("CreateTime")
    protected Long createTime;
    @XStreamAlias("MsgType")
    @XStreamConverter(XStreamCDataConverter.class)
    protected String msgType;

    public static TextBuilder TEXT() {
        return new TextBuilder();
    }

    public static ImageBuilder IMAGE() {
        return new ImageBuilder();
    }

    public static MusicBuilder MUSIC() {
        return new MusicBuilder();
    }

    public static NewsBuilder NEWS() {
        return new NewsBuilder();
    }

    public String toXml() {
        return (String) XStreamTransformer.toXml(this.getClass(), this);
    }

    public WxMpXmlOutMessage() {
    }

    public String getToUserName() {
        return this.toUserName;
    }

    public String getFromUserName() {
        return this.fromUserName;
    }

    public Long getCreateTime() {
        return this.createTime;
    }

    public String getMsgType() {
        return this.msgType;
    }

    public void setToUserName(String toUserName) {
        this.toUserName = toUserName;
    }

    public void setFromUserName(String fromUserName) {
        this.fromUserName = fromUserName;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }

    public void setMsgType(String msgType) {
        this.msgType = msgType;
    }

    @Override
    public String toString() {
        return "WxMpXmlOutMessage(toUserName=" + this.getToUserName() + ", fromUserName=" + this.getFromUserName() + ", createTime=" + this.getCreateTime() + ", msgType=" + this.getMsgType() + ")";
    }

}
