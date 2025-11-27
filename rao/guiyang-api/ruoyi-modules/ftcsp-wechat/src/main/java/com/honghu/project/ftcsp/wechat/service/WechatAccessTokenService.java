package com.honghu.project.ftcsp.wechat.service;

import cn.hutool.core.util.StrUtil;
import com.honghu.project.ftcsp.wechat.config.WechatConfig;
import com.honghu.project.ftcsp.wechat.util.WechatUtil;
import org.dromara.common.redis.utils.RedisUtils;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Objects;


@Service
public class WechatAccessTokenService {
    private final WechatConfig wechatConfig;

    public WechatAccessTokenService(WechatConfig wechatConfig) {
        this.wechatConfig = wechatConfig;
    }

    public String getAccessToken(String appId) {

        Object cacheObject = RedisUtils.getCacheObject("WECHAT-ACCESS-TOKEN-" + appId);
        if (Objects.nonNull(cacheObject)) {
            return String.valueOf(cacheObject);
        }
        String appSecret = wechatConfig.getAppSecret();
        String accessToken = WechatUtil.getWechatAccessToken(appId, appSecret);
        RedisUtils.setCacheObject("WECHAT-ACCESS-TOKEN-" + appId, accessToken, Duration.ofSeconds(7000L));
        return accessToken;
    }

    public String getWechatMpAccessToken(String mpAppId) {
        String accessToken = RedisUtils.getCacheObject("WECHAT-MP-ACCESS-TOKEN-" + mpAppId);
        if (StrUtil.isNotEmpty(accessToken)) {
            return accessToken;
        }
        String secret = wechatConfig.getMpAppSecret();
        accessToken = WechatUtil.getMpAccessToken(mpAppId, secret);
        if (StrUtil.isEmpty(accessToken)) {
            throw new RuntimeException("获取微信小程序的accessToken失败!");
        }
        RedisUtils.setCacheObject("WECHAT-MP-ACCESS-TOKEN-" + mpAppId, accessToken, Duration.ofSeconds(7120L));
        return accessToken;
    }
}
