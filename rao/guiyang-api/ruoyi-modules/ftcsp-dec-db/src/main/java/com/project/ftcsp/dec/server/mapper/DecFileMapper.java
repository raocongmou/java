package com.project.ftcsp.dec.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.ftcsp.dec.server.entity.DecFileEntity;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/***
 * @Author: ftcsp-001
 * @Date: 2023/12/4 16:20
 * @Description: TODO
 * @Version 1.0
 ***/
@Mapper
public interface DecFileMapper extends BaseMapper<DecFileEntity> {
    List<DecFileEntity> selectTodo();


}
