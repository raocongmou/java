package com.honghu.project.ftcsp.wechat.model.xml.util;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamConverter;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serializable;

/**
 * @Author: wizard
 * @Time: 2019/11/26 13:43
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */


@XStreamAlias("HardWare")
public class HardWare implements Serializable {
    private static final long serialVersionUID = -1295785297354896461L;
    @XStreamAlias("MessageView")
    @XStreamConverter(XStreamCDataConverter.class)
    private String messageView;
    @XStreamAlias("MessageAction")
    @XStreamConverter(XStreamCDataConverter.class)
    private String messageAction;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
    }

    public HardWare() {
    }

    public String getMessageView() {
        return this.messageView;
    }

    public String getMessageAction() {
        return this.messageAction;
    }

    public void setMessageView(String messageView) {
        this.messageView = messageView;
    }

    public void setMessageAction(String messageAction) {
        this.messageAction = messageAction;
    }

}

