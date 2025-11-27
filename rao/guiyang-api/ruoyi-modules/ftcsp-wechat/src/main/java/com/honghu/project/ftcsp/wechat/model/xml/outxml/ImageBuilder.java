package com.honghu.project.ftcsp.wechat.model.xml.outxml;


import com.honghu.project.ftcsp.wechat.model.xml.WxMpXmlOutImageMessage;

/**
 * @Author: wizard
 * @Time: 2019/11/26 13:52
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */

public final class ImageBuilder extends BaseBuilder<ImageBuilder, WxMpXmlOutImageMessage> {
    private String mediaId;

    public ImageBuilder() {
    }

    public ImageBuilder mediaId(String media_id) {
        this.mediaId = media_id;
        return this;
    }

    @Override
    public WxMpXmlOutImageMessage build() {
        WxMpXmlOutImageMessage m = new WxMpXmlOutImageMessage();
        this.setCommon(m);
        m.setMediaId(this.mediaId);
        return m;
    }
}
