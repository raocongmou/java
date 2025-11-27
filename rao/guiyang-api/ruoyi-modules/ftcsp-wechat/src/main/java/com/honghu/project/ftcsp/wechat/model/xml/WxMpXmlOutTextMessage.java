package com.honghu.project.ftcsp.wechat.model.xml;

import com.honghu.project.ftcsp.wechat.model.xml.util.XStreamCDataConverter;
import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamConverter;

/**
 * @Author: wizard
 * @Time: 2019/11/26 13:38
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */
@XStreamAlias("xml")
public class WxMpXmlOutTextMessage extends WxMpXmlOutMessage {

    private static final long serialVersionUID = -3972786455288763361L;

    @XStreamAlias("Content")
    @XStreamConverter(XStreamCDataConverter.class)
    private String content;

    public WxMpXmlOutTextMessage() {
        this.msgType = "text";
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "WxMpXmlOutTextMessage(content=" + this.getContent() + ")";
    }

}
