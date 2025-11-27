package org.dromara.system.controller;

import cn.hutool.json.JSONObject;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.vo.SysUserVo;
import org.dromara.system.service.impl.SysUserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RequiredArgsConstructor
@RestController
@ResponseBody
@RequestMapping("/outpage")
public class OutpageController {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/tttt")
    public R<String> tttt(HttpServletRequest request){
//        LoginHelper.getLoginUser();

//        httpHeaders.set
//        restTemplate
        return R.ok("aaa", "bbb");
    }
    @Autowired
    private SysUserServiceImpl sysUserService;
    @GetMapping("/getUserinfo")
    public R<JSONObject> getUserinfo(HttpServletRequest request){
        LoginUser loginUser = LoginHelper.getLoginUser();
        SysUserVo sysUserVo = sysUserService.selectUserById(loginUser.getEmployeeid());
        JSONObject company = new JSONObject();
        company.put("No","VD001");
        company.put("companyName","企业1");

        JSONObject res = new JSONObject();
        res.put("user", sysUserVo);
        res.put("company", company);

        return R.ok(res);
    }
}
