package com.honghu.project.ftcsp.wechat.util;

import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONObject;
import com.honghu.project.ftcsp.wechat.model.form.GenerateMpQrCodeFo;
import com.honghu.project.ftcsp.wechat.model.form.GenerateQrCodeFo;
import com.honghu.project.ftcsp.wechat.model.result.WechatMiniProgramUserInfoResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

public class WechatUtil {

    private final static Logger logger = LoggerFactory.getLogger(WechatUtil.class);

    private static final String URL_WX_GENERATE_QR_CODE
        = "https://api.weixin.qq.com/cgi-bin/qrcode/create?access_token=%s";

    public static String generateQrCode(String accessToken, GenerateQrCodeFo vo) {
        String url = String.format(URL_WX_GENERATE_QR_CODE, accessToken);
        return HttpUtil.createPost(url).contentType("application/json").body(JSONObject.toJSONString(vo)).execute().body();
    }


    private static final String URL_WX_GENERATE_MP_QR_CODE = "https://api.weixin.qq.com/wxa/getwxacodeunlimit?access_token=%s";

    public static byte[] generateMpQrCode(String wechatMpAccessToken, GenerateMpQrCodeFo vo) {
        String url = String.format(URL_WX_GENERATE_MP_QR_CODE, wechatMpAccessToken);
        return HttpUtil.createPost(url).contentType("application/json").
            body(JSONObject.toJSONString(vo)).execute().bodyBytes();
    }

    private final static String MP_USER_INFO_URL = "https://api.weixin.qq.com/sns/jscode2session?appid=%s&secret=%s&js_code=%s&grant_type=authorization_code";


    /**
     * @param wechatMpAppId
     * @param mpAppSecret
     * @param sessionCode
     * @return
     */
    public static WechatMiniProgramUserInfoResult getOpenIdByWechatMiniProgram(String wechatMpAppId, String mpAppSecret, String sessionCode) {
        String url = String.format(MP_USER_INFO_URL, wechatMpAppId, mpAppSecret, sessionCode);
        String getResult = HttpUtil.createGet(url).contentType("application/json").execute().body();
        logger.info("用sessionCode={}换取微信小程序的用户信息={}", sessionCode, getResult);
        return JSONObject.parseObject(getResult, WechatMiniProgramUserInfoResult.class);
    }

    private final static String URL_WECHAT_ACCESS_TOKEN =
        "https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid=%s&secret=%s";

    public static String getWechatAccessToken(String appId, String appSecret) {
        String url = String.format(URL_WECHAT_ACCESS_TOKEN, appId, appSecret);
        String getResult = HttpUtil.createGet(url).contentType("application/json").execute().body();
        try {
            JSONObject jsonObject = JSONObject.parseObject(getResult);
            return jsonObject.getString("access_token");
        } catch (Exception e) {
            logger.error("获取微信公众号的accessToken失败，{},{},{}", e.getMessage(), e.getLocalizedMessage(), e.getStackTrace());
        }
        return null;
    }

    private final static String URL_WECHAT_MP_ACCESS_TOKEN = "https://api.weixin.qq.com/cgi-bin/stable_token";

    public static String getMpAccessToken(String mpAppId, String secret) {
        Map<String, String> map = new HashMap<>();
        map.put("grant_type", "client_credential");
        map.put("appid", mpAppId);
        map.put("secret", secret);
        String body = HttpUtil.createPost(URL_WECHAT_MP_ACCESS_TOKEN).contentType("application/json").
            body(JSONObject.toJSONString(map)).execute().body();
        logger.info("获取小程序的accessToken.参数={},响应={}", map, body);
        try {
            JSONObject jsonObject = JSONObject.parseObject(body);
            return jsonObject.getString("access_token");
        } catch (Exception e) {
            logger.error("获取微信小程序的accessToken失败，{},{},{}", e.getMessage(), e.getLocalizedMessage(), e.getStackTrace());
        }
        return null;
    }
}
