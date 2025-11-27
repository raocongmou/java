package com.honghu.project.ftcsp.wechat.controller;

import cn.hutool.core.util.StrUtil;
import com.honghu.project.ftcsp.wechat.config.WechatConfig;
import com.honghu.project.ftcsp.wechat.model.result.WechatMiniProgramUserInfoResult;
import com.honghu.project.ftcsp.wechat.service.WechatQrCodeService;
import org.dromara.common.core.domain.R;
import org.dromara.common.redis.utils.RedisUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping("/wechatMp")
public class WechatMpController {

    private final WechatConfig wechatConfig;
    private final WechatQrCodeService wechatQrCodeService;

    public WechatMpController(WechatConfig wechatConfig, WechatQrCodeService wechatQrCodeService) {
        this.wechatConfig = wechatConfig;
        this.wechatQrCodeService = wechatQrCodeService;
    }

    @GetMapping("/getUserMpInfo/{sessionCode}")
    public @ResponseBody R getUserMpInfo(@PathVariable String sessionCode) {
        String mpAppId = wechatConfig.getMpAppId();
        WechatMiniProgramUserInfoResult mpUserInfo = wechatQrCodeService.getMpUserInfo(mpAppId, sessionCode);
        if (Objects.isNull(mpUserInfo)) {
            return R.fail("获取用户的微信小程序openId失败", null);
        }
        String openid = mpUserInfo.getOpenid();
        if (StrUtil.isEmpty(openid)) {
            return R.fail("获取用户的微信小程序openId失败", mpUserInfo);
        }
        return R.ok("成功", openid);
    }

    @GetMapping("/getUserMpInfoByLoginUid/{loginUid}")
    public @ResponseBody R getUserMpInfoByLoginUid(@PathVariable String loginUid) {
        String openId = RedisUtils.getCacheObject(loginUid);
        return R.ok("成功", openId);
    }
}
