package rao.congmou.hello.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;
import rao.congmou.hello.entity.User;

import java.util.ArrayList;

@RestController
public class HelloController {

    // @GetMapping("/hello")
    @RequestMapping(value = "/hello", method = RequestMethod.GET)
    public ArrayList<String> hello(@RequestParam(value = "nickname", required = false) String name) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Hello");
        list.add("World");
        list.add("Hello");
        list.add("World");
        list.add("Hello");
        list.add("Hello");
        list.add(name);
        return list;
    }

    @RequestMapping(value = "/post", method = RequestMethod.POST)
    public String postRequest(String name1, String name2) {
        return name1 + " " + name2;
    }

    @RequestMapping(value = "/user", method = RequestMethod.POST)
    public User getUserInfo() {
        User user = new User(1, "rao", "123456", "2025-08-31");
        return user;
    }

    @RequestMapping(value = "/getUser", method = RequestMethod.POST)
    public User getUserInfo(@RequestBody User user) {
        System.out.println("用户信息-姓名:" + user.getUsername());
        System.out.println("用户信息-密码:" + user.getPassword());
        return user;
    }

    @GetMapping("/user/{id}")
    public int getUserById(@PathVariable int id) {
        System.out.println(id);
        return id;
    }
}
