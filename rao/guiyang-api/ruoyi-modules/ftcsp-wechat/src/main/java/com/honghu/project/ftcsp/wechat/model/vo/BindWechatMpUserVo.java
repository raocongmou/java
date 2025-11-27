package com.honghu.project.ftcsp.wechat.model.vo;

public class BindWechatMpUserVo {
    private String wechatMpAppId;
    private String sessionCode;
    private String bindUserId;
    private String loginUid;


    public BindWechatMpUserVo() {
    }

    @Override
    public String toString() {
        return "BindWechatMpUserVo{" +
            "wechatMpAppId='" + wechatMpAppId + '\'' +
            ", sessionCode='" + sessionCode + '\'' +
            ", bindUserId='" + bindUserId + '\'' +
            '}';
    }

    public String getWechatMpAppId() {
        return wechatMpAppId;
    }

    public void setWechatMpAppId(String wechatMpAppId) {
        this.wechatMpAppId = wechatMpAppId;
    }

    public String getSessionCode() {
        return sessionCode;
    }

    public void setSessionCode(String sessionCode) {
        this.sessionCode = sessionCode;
    }

    public String getBindUserId() {
        return bindUserId;
    }

    public void setBindUserId(String bindUserId) {
        this.bindUserId = bindUserId;
    }

    public String getLoginUid() {
        return loginUid;
    }

    public void setLoginUid(String loginUid) {
        this.loginUid = loginUid;
    }
}
