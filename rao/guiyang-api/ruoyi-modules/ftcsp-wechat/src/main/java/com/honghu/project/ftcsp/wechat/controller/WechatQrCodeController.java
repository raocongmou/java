package com.honghu.project.ftcsp.wechat.controller;

import com.honghu.project.ftcsp.wechat.model.vo.BindWechatMpUserVo;
import com.honghu.project.ftcsp.wechat.service.WechatQrCodeService;
import org.dromara.common.core.domain.R;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wechat/qrCode")
public class WechatQrCodeController {

    private final WechatQrCodeService wechatQrCodeService;

    public WechatQrCodeController(WechatQrCodeService wechatQrCodeService) {
        this.wechatQrCodeService = wechatQrCodeService;
    }

    /**
     * 创建一个 绑定外综服和微信公众号的
     *
     * @return
     */
    @GetMapping("/generateWechatBindCode/{uaaUserNo}")
    public R generateWechatBindCode(@PathVariable("uaaUserNo") String uaaUserNo) {
        return wechatQrCodeService.generateWechatQrCode(uaaUserNo);
    }


    /**
     * 创建一个 绑定外综服和微信小程序的
     * <p>
     * https://hh.gywzf.com/api/ftcsp-wechat/wechat/qrCode/generateWechatMpQrCode/admin
     *
     * @return
     */
    @GetMapping("/generateWechatMpQrCode/{uaaUserNo}")
    public R generateWechatMpBindCode(@PathVariable("uaaUserNo") String uaaUserNo) {
        return wechatQrCodeService.generateWechatMpQrCode(uaaUserNo);
    }

    /**
     * 创建一个 绑定外综服和微信小程序的 这个接口应该是白名单接口，
     * <p>
     * /etp-message/wechatMp/bindWechatMpUser
     *
     * @return
     */
    @PostMapping("/bindWechatMpUser")
    public R bindWechatMpUser(@RequestBody BindWechatMpUserVo bindVo) {
        return wechatQrCodeService.bindWechatMpUser(bindVo);
    }


    /**
     * 创建一个 绑定外综服和微信小程序的
     *
     * @return
     */
    @GetMapping("/generateWechatMpAuthLoginQrCode")
    public R generateWechatMpAuthLogin() {
        return wechatQrCodeService.generateWechatMpAuthLoginQrCode();
    }

    /**
     * 创建一个 绑定外综服和微信小程序的 这个接口应该是白名单接口，
     * <p>
     * /etp-message/wechatMp/bindWechatMpUser
     *
     * @return
     */
    @PostMapping("/mpUserAuthLogin")
    public R mpUserAuthLogin(@RequestBody BindWechatMpUserVo bindVo) {
        return wechatQrCodeService.mpUserAuthLogin(bindVo);
    }





}
