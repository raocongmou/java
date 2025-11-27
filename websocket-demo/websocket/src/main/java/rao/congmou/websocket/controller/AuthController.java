package rao.congmou.websocket.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import rao.congmou.websocket.entity.UserEntity;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final String SECRET_KEY = "chatapp-secret";

//    public AuthController(UserMapper userMapper) {
//        this.userMapper = userMapper;
//    }

    @PostMapping("/login")
//    public Map<String,Object> login(@RequestParam String username){
//        UserEntity user = userMapper.selectOne(new QueryWrapper<UserEntity>().eq("username", username));
//        if(user==null){
//            user = new UserEntity();
//            user.setUsername(username);
//            userMapper.insert(user);
//        }
//        String token = Jwts.builder()
//                .setSubject(user.getId().toString())
//                .signWith(SignatureAlgorithm.HS256, SECRET_KEY.getBytes())
//                .compact();
//        return Map.of("userId", user.getId(), "token", token);
//    }

    public Integer verifyToken(String token){
        try{
            String userId = Jwts.parser()
                    .setSigningKey(SECRET_KEY.getBytes())
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();
            return Integer.parseInt(userId);
        }catch(Exception e){
            return null;
        }
    }
}