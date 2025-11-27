package rao.congmou.hello.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import rao.congmou.hello.entity.User;
import rao.congmou.hello.mapper.UserMapper;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserMapper userMapper;

    @GetMapping("/user")
    public List<User> query() {
        List<User> list = userMapper.selectList(null);
        System.out.println(list);
        return list;
    }
}
