package com.honghu.project.ftcsp.wechat.model.xml.outxml;


import com.honghu.project.ftcsp.wechat.model.xml.WxMpXmlOutTextMessage;

/**
 * @Author: wizard
 * @Time: 2019/11/26 13:53
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */
public final class TextBuilder extends BaseBuilder<TextBuilder, WxMpXmlOutTextMessage> {
    private String content;

    public TextBuilder() {
    }

    public TextBuilder content(String content) {
        this.content = content;
        return this;
    }

    @Override
    public WxMpXmlOutTextMessage build() {
        WxMpXmlOutTextMessage m = new WxMpXmlOutTextMessage();
        this.setCommon(m);
        m.setContent(this.content);
        return m;
    }
}
