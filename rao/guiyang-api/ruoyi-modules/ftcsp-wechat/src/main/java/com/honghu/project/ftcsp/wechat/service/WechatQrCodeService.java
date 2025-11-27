package com.honghu.project.ftcsp.wechat.service;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.honghu.project.ftcsp.wechat.config.WechatConfig;
import com.honghu.project.ftcsp.wechat.entity.SysUserEntity;
import com.honghu.project.ftcsp.wechat.model.form.GenerateMpQrCodeFo;
import com.honghu.project.ftcsp.wechat.model.form.GenerateQrCodeFo;
import com.honghu.project.ftcsp.wechat.model.result.QrCodeResult;
import com.honghu.project.ftcsp.wechat.model.result.WechatMiniProgramUserInfoResult;
import com.honghu.project.ftcsp.wechat.model.vo.BindWechatMpUserVo;
import com.honghu.project.ftcsp.wechat.model.xml.WxMpXmlMessage;
import com.honghu.project.ftcsp.wechat.model.xml.WxMpXmlOutMessage;
import com.honghu.project.ftcsp.wechat.model.xml.WxMpXmlOutTextMessage;
import com.honghu.project.ftcsp.wechat.service.impl.SysUserServiceImpl;
import com.honghu.project.ftcsp.wechat.util.WechatUtil;
import org.dromara.common.core.domain.R;
import org.dromara.common.redis.utils.RedisUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.*;

/**
 * 微信二维码创建服务
 */
@Service
public class WechatQrCodeService {

    private final static int WECHAT_QR_CODE_EXPIRE_SECONDS = 10 * 60;
    private final static Duration WECHAT_QR_CODE_DURATION = Duration.ofSeconds(WECHAT_QR_CODE_EXPIRE_SECONDS);
    private final static Logger logger = LoggerFactory.getLogger(WechatQrCodeService.class);

    private final SysUserServiceImpl sysUserServiceImpl;
    //    private final IaEmployeeXServiceImpl iaEmployeeXServiceImpl;
    private final WechatAccessTokenService wechatAccessTokenService;
    private final WechatConfig wechatConfig;

    public WechatQrCodeService(SysUserServiceImpl sysUserServiceImpl, WechatAccessTokenService wechatAccessTokenService, WechatConfig wechatConfig) {
        this.sysUserServiceImpl = sysUserServiceImpl;

        this.wechatAccessTokenService = wechatAccessTokenService;
        this.wechatConfig = wechatConfig;
    }


    /**
     * 创建用户绑定微信公众号
     *
     * @param uaaUserNo
     * @return
     */
    public R generateWechatQrCode(String uaaUserNo) {
        String uuid = StrUtil.uuid().replace("-", "").substring(0, 19);
        String sceneStr = "Wechat-Bind:" + uuid + ":" + uaaUserNo;
        /**
         *  10分钟有效
         */
        GenerateQrCodeFo tempQrCode = GenerateQrCodeFo.createTempQrCode(WECHAT_QR_CODE_EXPIRE_SECONDS, sceneStr);
        String accessToken = getAccessToken();
        String result = WechatUtil.generateQrCode(accessToken, tempQrCode);
        logger.info("创建个人的公众号二维码，结果={}", result);
        QrCodeResult qrCodeResult = JSONObject.parseObject(result, QrCodeResult.class);
        String ticket = qrCodeResult.getTicket();
        if (StrUtil.isEmpty(ticket)) {
            return R.fail("创建当前用户的二维码失败!");
        }

        RedisUtils.setCacheObject("wechat-qrcode-" + ticket, uaaUserNo, WECHAT_QR_CODE_DURATION);
        Map<String, String> map = new HashMap<>();
        map.put("qrCodeUrl", "https://mp.weixin.qq.com/cgi-bin/showqrcode?ticket=" + ticket);
        map.put("expTime", String.valueOf(WECHAT_QR_CODE_EXPIRE_SECONDS));
        return R.ok(map);
    }


    /**
     * 创建微信小程序的二维码
     *
     * @param uaaUserNo
     * @return
     */
    public R generateWechatMpQrCode(String uaaUserNo) {
//        String imgFileName = "/usr/local/project-jar/etp-message/file/mpQrImg/" + uaaUserNo + ".jpg";
        String imgFileName = wechatConfig.getWechatMpQrCodeTempDir() + uaaUserNo;
        Path path = Paths.get(imgFileName);
        boolean exists = Files.exists(path);
        if (exists) {
            logger.info("小程序二维码已经存在，直接返回!");
            byte[] bytes = null;
            try {
                bytes = Files.readAllBytes(path);
            } catch (IOException e) {
                logger.error("读取本地的文件失败，文件路径={}。cause={}。StackTrace={}，message={}，", imgFileName, e.getCause(), e.getStackTrace(), e.getMessage());
                throw new RuntimeException("读取本地的图片文件失败!");
            }
            QrCodeResult qrCodeResult = new QrCodeResult();
            qrCodeResult.setUrl(Base64.getEncoder().encodeToString(bytes));
            return R.ok(qrCodeResult);
        }
        String wechatMpAccessToken = wechatAccessTokenService.getWechatMpAccessToken(wechatConfig.getMpAppId());
        GenerateMpQrCodeFo vo = new GenerateMpQrCodeFo();
        vo.setPage("pages/index/index");
        vo.setScene("bindUser=" + uaaUserNo);
        vo.setCheck_path(true);
        //正式版为 "release"，体验版为 "trial"，开发版为 "develop"
        vo.setEnv_version("release");
        byte[] bytes = WechatUtil.generateMpQrCode(wechatMpAccessToken, vo);
        if (bytes.length == 0) {
            throw new RuntimeException("用户生成小程序码异常!");
        }
        FileUtil.writeBytes(bytes, imgFileName);
        QrCodeResult qrCodeResult = new QrCodeResult();
        qrCodeResult.setUrl(Base64.getEncoder().encodeToString(bytes));
        return R.ok(qrCodeResult);
    }

    /**
     * 绑定微信小程序 用户
     *
     * @param bindVo
     * @return
     */
    public R bindWechatMpUser(BindWechatMpUserVo bindVo) {
        String wechatMpAppId = bindVo.getWechatMpAppId();
        String sessionCode = bindVo.getSessionCode();
        WechatMiniProgramUserInfoResult openIdByWechatMiniProgram = getMpUserInfo(wechatMpAppId, sessionCode);
        if (Objects.isNull(openIdByWechatMiniProgram)) {
            throw new RuntimeException("通过用户的sessionCode换取小程序用户信息错误!");
        }
        if (StrUtil.isEmpty(openIdByWechatMiniProgram.getOpenid())) {
            throw new RuntimeException("通过用户的sessionCode换取小程序用户信息错误! wechat.errmsg=" + openIdByWechatMiniProgram.getErrmsg());
        }
        // 系统的userid
        String bindUserId = bindVo.getBindUserId();
        // 微信小程序的id
        String mpOpenid = openIdByWechatMiniProgram.getOpenid();
        SysUserEntity sysUserEntity = sysUserServiceImpl.selectByUserName(bindUserId);
        if (Objects.isNull(sysUserEntity)) {
            throw new RuntimeException("错误的信息，用户不存在!");
        }
        String wxMpOpenId = sysUserEntity.getWxMpOpenId();
        if (StrUtil.isEmpty(wxMpOpenId)) {
            sysUserEntity.setWxMpOpenId(mpOpenid);
            sysUserServiceImpl.updateWxMpOpenId(sysUserEntity);
            return R.ok("绑定成功");
        }
        if (wxMpOpenId.equals(mpOpenid)) {
            return R.ok("绑定成功");
        }
        return R.fail("当前用户以及绑定其他的小程序用户，请解绑之后重新操作!");
    }


    /**
     * 绑定 微信公众号用户
     *
     * @param appId
     * @param inMessage
     * @return
     */
    public WxMpXmlOutMessage bindUser(String appId, WxMpXmlMessage inMessage) {
        String eventKey = inMessage.getEventKey();
        logger.info("sceneStr[eventKey]={}", eventKey);
        String ticket = inMessage.getTicket();
        String uaaUserNo = String.valueOf(RedisUtils.getCacheObject("wechat-qrcode-" + ticket));
        String userOpenId = inMessage.getFromUser();
        String toUser = inMessage.getToUser();
        WxMpXmlOutTextMessage build1 = WxMpXmlOutMessage.TEXT().build();
        build1.setMsgType("text");
        build1.setCreateTime(System.currentTimeMillis());
        build1.setToUserName(userOpenId);
        build1.setFromUserName(toUser);
        if (StrUtil.isEmpty(uaaUserNo)) {
            build1.setContent("错误的场景号码，无法绑定外综服用户! ticket=" + ticket);
            return build1;
        }
        SysUserEntity sysUserEntity = sysUserServiceImpl.selectByUserName(uaaUserNo);
        if (Objects.isNull(sysUserEntity)) {
            build1.setContent("错误的场景号码，无法绑定外综服用户，用户不存在! ticket=" + ticket);
            return build1;
        }
        List<SysUserEntity> sysUserEntities = sysUserServiceImpl.selectByWxOpenId(userOpenId);
        /// 微信公众号没有绑定其他人。
        if (CollectionUtils.isEmpty(sysUserEntities)) {
            String wxOpenId = sysUserEntity.getWxOpenId();
            if (StrUtil.isEmpty(wxOpenId)) {
                sysUserEntity.setWxOpenId(userOpenId);
                sysUserServiceImpl.updateWxOpenId(sysUserEntity);
                build1.setContent("已经成功绑定外综服用户! 当前网页二维码界面可以关闭!");
                return build1;
            }
            if (wxOpenId.equals(userOpenId)) {
                build1.setContent("已经成功绑定外综服用户! 当前网页二维码界面可以关闭!");
                return build1;
            }
            build1.setContent("当前用户已经绑定了其他的微信号，如需要换绑，请先解绑!");
            return build1;
        }
        if (sysUserEntities.size() > 1) {
            build1.setContent("当前微信绑定了多个用户，请先解绑!");
            return build1;
        }
        String employeeNo = sysUserEntities.get(0).getUserName();
        if (employeeNo.equals(uaaUserNo)) {
            build1.setContent("已经成功绑定外综服用户! 当前网页二维码界面可以关闭!");
            return build1;
        }
        build1.setContent("当前微信绑定了其他的用户，请先解绑! 绑定用户编码=" + employeeNo);
        return build1;
    }


    /**
     * 通过sessionCode 获取小程序用户的openId;
     *
     * @param wechatMpAppId
     * @param sessionCode
     * @return
     */
    public WechatMiniProgramUserInfoResult getMpUserInfo(String wechatMpAppId, String sessionCode) {
        String mpAppSecret = wechatConfig.getMpAppSecret();
        return WechatUtil.getOpenIdByWechatMiniProgram(wechatMpAppId, mpAppSecret, sessionCode);
    }


    /**
     * 获取微信的accessToken
     *
     * @return
     */
    private String getAccessToken() {
        String appId = wechatConfig.getAppId();
        logger.error("appId={}", appId);
        return wechatAccessTokenService.getAccessToken(appId);
    }

    public R generateWechatMpAuthLoginQrCode() {
        String wechatMpAccessToken = wechatAccessTokenService.getWechatMpAccessToken(wechatConfig.getMpAppId());
        GenerateMpQrCodeFo vo = new GenerateMpQrCodeFo();
        String uuid = StrUtil.uuid().replace("-", "").substring(0, 19);
        vo.setPage("pages/webLogin/webLogin");
        vo.setScene("loginUid=" + uuid);
        vo.setCheck_path(false);
        //正式版为 "release"，体验版为 "trial"，开发版为 "develop"
        vo.setEnv_version("release");
        byte[] bytes = WechatUtil.generateMpQrCode(wechatMpAccessToken, vo);
        if (bytes.length == 0) {
            throw new RuntimeException("用户!");
        }
        QrCodeResult qrCodeResult = new QrCodeResult();
        qrCodeResult.setUrl(Base64.getEncoder().encodeToString(bytes));
        qrCodeResult.setTicket(uuid);
        RedisUtils.setCacheObject(uuid, "", WECHAT_QR_CODE_DURATION);
        return R.ok(qrCodeResult);
    }

    public R mpUserAuthLogin(BindWechatMpUserVo bindVo) {
        String loginUid = bindVo.getLoginUid();
        if (StrUtil.isEmpty(loginUid)) {
            throw new RuntimeException("错误的loginUid,不可为空!");
        }
        String sessionCode = bindVo.getSessionCode();
        if (StrUtil.isEmpty(sessionCode)) {
            throw new RuntimeException("错误的小程序授权码，不可为空!");
        }
        String mpAppId = wechatConfig.getMpAppId();
        WechatMiniProgramUserInfoResult mpUserInfo = getMpUserInfo(mpAppId, sessionCode);
        if (Objects.isNull(mpUserInfo)) {
            return R.fail("获取用户的微信小程序openId失败", null);
        }
        String openid = mpUserInfo.getOpenid();
        if (StrUtil.isEmpty(openid)) {
            return R.fail("获取用户的微信小程序openId失败", mpUserInfo);
        }
        RedisUtils.setCacheObject(loginUid, openid);
        return R.ok("授权成功！", null);
    }
}
