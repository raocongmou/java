package com.rao.controller;

import java.util.List;

import com.rao.entity.UserEntity;
import com.rao.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MsSqlServerTest {
    @Autowired
    UserMapper userMapper;
    @RequestMapping("/")
    public List<UserEntity> test() {
        return userMapper.findAll();
    }

}
