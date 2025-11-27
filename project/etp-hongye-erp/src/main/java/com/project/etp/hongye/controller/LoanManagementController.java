package com.project.etp.hongye.controller;

import com.alibaba.fastjson.JSONObject;
import com.project.etp.hongye.service.LoanManagementService;
import com.project.etp.hongye.util.AjaxResult;
import com.project.etp.hongye.vo.qo.list.EpAccountListQo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/21 10:57
 * @Description: 费用科目
 * @Version 1.0
 ***/
@RestController
@RequestMapping("/loanManagement")
public class LoanManagementController extends BaseController {

    private final static Logger logger = LoggerFactory.getLogger(LoanManagementController.class);
    private final LoanManagementService loanManagementService;

    public LoanManagementController(LoanManagementService loanManagementService) {
        this.loanManagementService = loanManagementService;
    }

    @PostMapping("/list")
    public @ResponseBody
    AjaxResult list(@RequestBody EpAccountListQo qo) {
        logger.info("请求的参数-{}", JSONObject.toJSON(qo));
        String userNo = getUserNo();
        qo.setUserNo(userNo);
        return loanManagementService.list(qo);
    }

}
