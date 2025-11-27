package com.honghu.project.ftcsp.wechat.config;

import cn.hutool.core.util.StrUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

@RefreshScope
@Configuration
public class WechatConfig {

    @Value("${wechat.app.id}")
    private String appId;

    @Value("${wechat.app.secret}")
    private String appSecret;

    @Value("${wechat.mp.app.id}")
    private String mpAppId;

    @Value("${wechat.mp.app.secret}")
    private String mpAppSecret;

    @Value("${wechat.mp.qrcode.temp.dir}")
    private String wechatMpQrCodeTempDir;

    @Value("${wechat.app.host.token}")
    private String wechatAppHostToken;


    public String getAppId() {
        return StrUtil.trimToEmpty(appId);
    }

    public String getMpAppId() {
        return StrUtil.trimToEmpty(mpAppId);
    }

    public String getWechatMpQrCodeTempDir() {
        return StrUtil.trimToEmpty(wechatMpQrCodeTempDir);
    }

    public String getMpAppSecret() {
        return StrUtil.trimToEmpty(mpAppSecret);
    }

    public String getAppSecret() {
        return StrUtil.trimToEmpty(appSecret);
    }

    public String getWechatAppHostToken() {
        return StrUtil.trimToEmpty(wechatAppHostToken);
    }


}
