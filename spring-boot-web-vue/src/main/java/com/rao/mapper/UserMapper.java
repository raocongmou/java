package com.rao.mapper;

import java.util.List;

import com.rao.entity.UserEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {
    @Select("select * from UserTable")
    List<UserEntity> findAll();
}
