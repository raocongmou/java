package rao.congmou.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import rao.congmou.dao.UserDao;
import rao.congmou.pojo.User;
import rao.congmou.service.UserService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service("rao789")
//@Primary
public class UserServiceImpl2 implements UserService {

    @Autowired
    private UserDao userDao;

    public static int count = 0;

    @Override
    public List<User> findAll() {
        List<String> lines = userDao.findAll();
        log.info("UserServiceImpl:{}", lines);
        System.out.println("lines.stream()" + lines.stream());
        List<User> userList = lines.stream().map(line -> {
            this.count++;
            String[] parts = line.split(",");
            Integer id = Integer.parseInt(parts[0]);
            String username = parts[1];
            String password = parts[2];
            String name = parts[3];
            Integer age = Integer.parseInt(parts[4]);
            LocalDateTime updateTime = LocalDateTime.parse(parts[5], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            return new User(id, username, password, name, age, updateTime);
        }).collect(Collectors.toList());
        System.out.println("this.count" + this.count);
        return userList;
    }

    @Override
    public List<User> findAll2() {
        List<String> lines = userDao.findAll();
        List<User> listUser = lines.stream().map(line -> {
            String[] split = line.split(",");
            Integer id = Integer.parseInt(split[0]);
            String username = split[1];
            String password = split[2];
            String name = split[3];
            Integer age = Integer.parseInt(split[4]);
            LocalDateTime updateTime = LocalDateTime.parse(split[5], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            return new User(id + 200, username, password, name, age, updateTime);
        }).collect(Collectors.toList());
        return listUser;
    }
}
