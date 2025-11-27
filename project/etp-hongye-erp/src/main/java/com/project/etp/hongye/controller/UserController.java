package com.project.etp.hongye.controller;

import com.project.etp.hongye.service.ErpUserService;
import com.project.etp.hongye.util.AjaxResult;
import com.project.etp.hongye.vo.vo.UserHandleOrgVo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/21 17:14
 * @Description: TODO
 * @Version 1.0
 ***/
@RequestMapping("/user")
@RestController
public class UserController extends BaseController {

    private final ErpUserService erpUserService;

    public UserController(ErpUserService erpUserService) {
        this.erpUserService = erpUserService;
    }

    /**
     * 获取某个用户可以操作的平台公司、以及 部门
     *
     * @return
     */
    @GetMapping("/orgInfo")
    public @ResponseBody
    AjaxResult<List<UserHandleOrgVo>> userOrgInfo() {
        String userNo = getUserNo();
        return erpUserService.userOrgInfo(userNo);
    }


}
