package rao.congmou.mpdemo.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import rao.congmou.mpdemo.entity.User;
import rao.congmou.mpdemo.mapper.UserMapper;

import java.util.List;

@Api(tags = "用户管理")
@RestController
public class UserController {

    @Autowired
    private UserMapper userMapper;

    @GetMapping("/user")
    public List<User> query() {
        List<User> list = userMapper.selectList(null);
        return list;
    }

    @PostMapping("/user")
    public String save(User user) {
        int insert = userMapper.insert(user);
        System.out.println(user);
        if(insert > 0) {
            return "插入成功!";
        } else {
            return "插入失败!";
        }
    }

    @GetMapping("/user/findAll")
    public List<User> find() {
        return userMapper.selectAllUserAndOrders();
    }

    // 查找用户名为【zhangsan】
    @GetMapping("/user/findByUsername")
    public List<User> findByUsername() {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", "张三");
        return userMapper.selectList(queryWrapper);
    }
}
