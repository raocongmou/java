package rao.congmou.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import rao.congmou.pojo.Emp;
import rao.congmou.pojo.LoginInfo;
import rao.congmou.pojo.Result;
import rao.congmou.service.EmpService;

@RestController
@Slf4j
public class LoginController {

    @Autowired
    private EmpService empService;

    @PostMapping("/login")
    public Result getLoginInfo(@RequestBody Emp emp) {
        LoginInfo loginInfo = empService.login(emp);
        log.info("getLoginInfo:{}", emp);
        if(loginInfo != null) {
            return Result.success(loginInfo);
        } else {
            return Result.error("用户名或密码错误!");
        }
    }
}
