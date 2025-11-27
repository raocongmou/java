package com.honghu.project.ftcsp.wechat.model.xml.outxml;


import com.honghu.project.ftcsp.wechat.model.xml.WxMpXmlOutNewsMessage;

/**
 * @Author: wizard
 * @Time: 2019/11/26 13:53
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */
public class NewsBuilder extends BaseBuilder<NewsBuilder, WxMpXmlOutNewsMessage> {

    private WxMpXmlOutNewsMessage.Item item;

    public NewsBuilder() {
    }

    public NewsBuilder item(WxMpXmlOutNewsMessage.Item item) {
        this.item = item;
        return this;
    }

    @Override
    public WxMpXmlOutNewsMessage build() {
        WxMpXmlOutNewsMessage m = new WxMpXmlOutNewsMessage();
        this.setCommon(m);
        m.addArticle(item);
        return m;
    }
}
