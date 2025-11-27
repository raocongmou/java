package rao.congmou.controller;

import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rao.congmou.pojo.User;
import rao.congmou.service.UserService;

import java.util.List;

@RestController
public class UserController {

//    @Qualifier("rao456")
    @Autowired
    @Resource(name = "rao789")
    private UserService userService;

    @RequestMapping("/userList")
    public List<User> list() {
        // 调用service
        List<User> userList = userService.findAll();
        // 响应数据
        return userList;
    }

    @RequestMapping("/listStr")
    public List<User> listStr() {
        List<User> listStr = userService.findAll2();
        return listStr;
    }
}
