package rao.congmou.mapper;

import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;
import rao.congmou.pojo.User;

import java.util.List;

@Repository
@Mapper // 应用程序在运行时，会自动为该接口创建一个实现对象(代理对象),并且会自动将实现对象存入IOC容器 -bean
public interface UserMapper {

    // @Select("select * from user")
    List<User> findAll();

    @Delete("delete from user where id = #{id}")
    Integer deleteById(Integer id);

    @Insert("insert into user(username, password, name, age) values(#{username}, #{password}, #{name}, #{age})")
    int insert(User user);

    @Update("update user set username = #{username}, password = #{password}, name = #{name} where id = #{id}")
    int update(User user);

    // @Select("select * from user where username=#{username} and password=#{password}")
    User getUserByUsernameAndPassword(String username, String password);
}
