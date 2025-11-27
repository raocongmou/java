package org.dromara.auth.service.impl;

import cn.dev33.satoken.secure.BCrypt;
import cn.dev33.satoken.stp.SaLoginModel;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.dromara.auth.domain.vo.LoginVo;
import org.dromara.auth.form.PasswordLoginBody;
import org.dromara.auth.properties.CaptchaProperties;
import org.dromara.auth.service.IAuthStrategy;
import org.dromara.auth.service.SysLoginService;
import org.dromara.common.core.constant.Constants;
import org.dromara.common.core.constant.GlobalConstants;
import org.dromara.common.core.enums.LoginType;
import org.dromara.common.core.exception.user.CaptchaException;
import org.dromara.common.core.exception.user.CaptchaExpireException;
import org.dromara.common.core.utils.MessageUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.utils.ValidatorUtils;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.redis.utils.RedisUtils;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.api.RemoteUserService;
import org.dromara.system.api.domain.vo.RemoteClientVo;
import org.dromara.system.api.model.LoginUser;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 *  小程序登录策略
 *
 * @author Michelle.Chung
 */
@Slf4j
@Service("Wechatmp" + IAuthStrategy.BASE_NAME)
@RequiredArgsConstructor
public class WechatmpAuthStrategy implements IAuthStrategy {

    private final CaptchaProperties captchaProperties;

    private final SysLoginService loginService;

    @DubboReference
    protected RemoteUserService remoteUserService;

    @Value("${wechatmp.baseurl}")
    private String mpbaseurl;

    @Override
    public LoginVo login(String body, RemoteClientVo client) {
        log.info("bodybodybodybody:{}",body);
        JSONObject param = JSONUtil.parseObj(body);
        if (ObjectUtil.isEmpty( param.get("sessionCode"))){
            throw new RuntimeException("缺少sessionCode");
        }
        //获取小程序的openid
        String URL = mpbaseurl + "/wechatMp/getUserMpInfo/"+param.get("sessionCode");
        log.info("URLURLURLURL:{}",URL);
//        String URL = mpbaseurl + "/system/CommonPDF/ttmp";
        String ret = HttpUtil.get(URL);
        log.info("retJson:{}",ret);
        JSONObject retJson = JSONUtil.parseObj(ret);
        String openid = retJson.getStr("data");
        if (ObjectUtil.isEmpty(openid)){
            throw new RuntimeException("获取小程序openid失败");
        }



        LoginUser loginUser = remoteUserService.getUserInfoByOpenid(openid);
        String clientId = "e5cd7e4891bf95d1d19206ce24a7b32e";

        loginUser.setClientKey("pc");
        loginUser.setDeviceType("pc");
        SaLoginModel model = new SaLoginModel();
        model.setDevice("pc");
        // 自定义分配 不同用户体系 不同 token 授权时间 不设置默认走全局 yml 配置
        // 例如: 后台用户30分钟过期 app用户1天过期
        model.setTimeout(604800);
        model.setActiveTimeout(1800);
        model.setExtra(LoginHelper.CLIENT_KEY, clientId);
        // 生成token
        LoginHelper.login(loginUser, model);

        LoginVo loginVo = new LoginVo();
        loginVo.setAccessToken(StpUtil.getTokenValue());
        loginVo.setExpireIn(StpUtil.getTokenTimeout());
        loginVo.setClientId(clientId);
        return loginVo;
    }

    /**
     * 校验验证码
     *
     * @param username 用户名
     * @param code     验证码
     * @param uuid     唯一标识
     */
    private void validateCaptcha(String tenantId, String username, String code, String uuid) {
        String verifyKey = GlobalConstants.CAPTCHA_CODE_KEY + StringUtils.blankToDefault(uuid, "");
        String captcha = RedisUtils.getCacheObject(verifyKey);
        RedisUtils.deleteObject(verifyKey);
        if (captcha == null) {
            loginService.recordLogininfor(tenantId, username, Constants.LOGIN_FAIL, MessageUtils.message("user.jcaptcha.expire"));
            throw new CaptchaExpireException();
        }
        if (!code.equalsIgnoreCase(captcha)) {
            loginService.recordLogininfor(tenantId, username, Constants.LOGIN_FAIL, MessageUtils.message("user.jcaptcha.error"));
            throw new CaptchaException();
        }
    }

}
