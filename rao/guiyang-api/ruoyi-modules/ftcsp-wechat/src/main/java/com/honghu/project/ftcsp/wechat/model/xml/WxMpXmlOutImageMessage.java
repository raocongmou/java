package com.honghu.project.ftcsp.wechat.model.xml;

import com.honghu.project.ftcsp.wechat.model.xml.util.XStreamMediaIdConverter;
import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamConverter;


/**
 * @Author: wizard
 * @Time: 2019/11/26 13:52
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */
@XStreamAlias("xml")
public class WxMpXmlOutImageMessage extends WxMpXmlOutMessage {
    private static final long serialVersionUID = -2684778597067990723L;
    @XStreamAlias("Image")
    @XStreamConverter(XStreamMediaIdConverter.class)
    private String mediaId;

    public WxMpXmlOutImageMessage() {
        this.msgType = "image";
    }

    public String getMediaId() {
        return this.mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    @Override
    public String toString() {
        return "WxMpXmlOutImageMessage(mediaId=" + this.getMediaId() + ")";
    }

}
