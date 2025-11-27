package com.project.etp.hongye.controller;

import com.project.etp.hongye.service.EpAccountService;
import com.project.etp.hongye.util.AjaxResult;
import com.project.etp.hongye.vo.qo.list.EpAccountListQo;
import org.aspectj.weaver.loadtime.Aj;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/25 15:08
 * @Description: TODO
 * @Version 1.0
 ***/
@RestController
@RequestMapping("/epAccount")
public class EpAccountController extends BaseController {

    private final static Logger logger = LoggerFactory.getLogger(EpAccountController.class);

    private final EpAccountService epAccountService;

    public EpAccountController(EpAccountService epAccountService) {
        this.epAccountService = epAccountService;
    }

    @PostMapping("/list1")
    public @ResponseBody
    AjaxResult list(@RequestBody String qo) {
        String userNo = getUserNo();
        logger.info("qo={}", qo);
        return AjaxResult.error("错误");
    }


    @PostMapping("/list")
    public @ResponseBody
    AjaxResult list(@RequestBody EpAccountListQo qo) {
        String userNo = getUserNo();
        qo.setUserNo(userNo);
        return epAccountService.list(qo);
    }


}
