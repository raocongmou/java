package org.dromara.system.controller.system;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.json.JSONObject;
import org.dromara.common.core.domain.R;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.tools.HttpAPIXsx;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/sso/generate/url")
public class SysSsoGenerateUrlController {

    @GetMapping("/gjwl")
    public R gjwl(@RequestParam Map<String, Object> param) {
        String path = param.get("path").toString();
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (LoginHelper.isSuperAdmin()) {
            return R.fail("请登录非超级管理员账号重试！");
        }
        String tokenValue = StpUtil.getTokenValue();
        HttpAPIXsx httpAPIXsx = new HttpAPIXsx(path, tokenValue);
        JSONObject jsonObject = new JSONObject();
        jsonObject.set("token", tokenValue);
        jsonObject.set("userId", loginUser.getEmployeeid());
        String query = httpAPIXsx.getQueryString(jsonObject);
        String ret = path + "?" + query;
        return R.ok("生成成功", ret);
    }


}
