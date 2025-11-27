package rao.congmou.mpdemo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;
import rao.congmou.mpdemo.entity.User;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    @Select("select * from user")
    public List<User> find();
    //    @Insert("insert into user values(#{id}, #{username}, #{password}, #{birthday})")
    //    public int insert(User user);

    @Select("select * from user where id = #{id}")
    User findById(int id);

    // 查询用户及其所有的订单
    @Select("select * from user")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "username", property = "username"),
            @Result(column = "password", property = "password"),
            @Result(column = "birthday", property = "birthday"),
            @Result(column = "id", property = "orders", javaType = List.class,
                    many=@Many(select = "rao.congmou.mpdemo.mapper.OrderMapper.selectByUid")
            )
    })
    List<User> selectAllUserAndOrders();
}
