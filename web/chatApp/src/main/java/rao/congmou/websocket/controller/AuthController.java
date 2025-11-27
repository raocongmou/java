package rao.congmou.websocket.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.web.bind.annotation.*;
import rao.congmou.websocket.entity.UserEntity;
import rao.congmou.websocket.mapper.UserMapper;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserMapper userMapper;

    public AuthController(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    // 简单按 username 登录/注册，返回 userId
    @PostMapping("/login")
    public Map<String, Object> login(@RequestParam String username) {
        UserEntity user = userMapper.selectOne(new QueryWrapper<UserEntity>().eq("username", username));
        if (user == null) {
            user = new UserEntity();
            user.setUsername(username);
            userMapper.insert(user);
        }
        return Map.of("userId", user.getId(), "username", user.getUsername());
    }
}
