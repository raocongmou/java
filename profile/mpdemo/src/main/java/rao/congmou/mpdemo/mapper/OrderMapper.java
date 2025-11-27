package rao.congmou.mpdemo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;
import rao.congmou.mpdemo.entity.Order;
import rao.congmou.mpdemo.entity.User;

import java.util.List;

@Mapper
public interface OrderMapper extends BaseMapper<Order> {
    @Select("select * from `order` where uid = #{uid}")
    List<Order> selectByUid(int uid);

    @Select("select * from `order`")
    List<Order> selectAll();

    @Select("select * from `order`")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "order_time", property = "orderTime"),
            @Result(column = "total", property = "total"),
            @Result(column = "uid", property = "user", javaType = User.class,
                    one=@One(select = "rao.congmou.mpdemo.mapper.UserMapper.findById")
            ),

    })
    List<Order> selectAllOrdersAndUser();
}
