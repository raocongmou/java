package com.honghu.project.ftcsp.wechat.model.xml.outxml;


import com.honghu.project.ftcsp.wechat.model.xml.WxMpXmlOutMessage;

/**
 * @Author: wizard
 * @Time: 2019/11/26 13:51
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */
public abstract class BaseBuilder<BuilderType, ValueType> {
    protected String toUserName;
    protected String fromUserName;

    public BaseBuilder() {
    }

    public BuilderType toUser(String touser) {
        this.toUserName = touser;
        return (BuilderType) this;
    }

    public BuilderType fromUser(String fromusername) {
        this.fromUserName = fromusername;
        return (BuilderType) this;
    }


    public abstract ValueType build();

    public void setCommon(WxMpXmlOutMessage m) {
        m.setToUserName(this.toUserName);
        m.setFromUserName(this.fromUserName);
        m.setCreateTime(System.currentTimeMillis() / 1000L);
    }
}
