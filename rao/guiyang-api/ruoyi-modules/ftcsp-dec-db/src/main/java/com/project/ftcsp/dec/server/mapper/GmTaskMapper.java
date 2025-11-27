package com.project.ftcsp.dec.server.mapper;

import com.project.ftcsp.dec.server.entity.GmTaskEntity;

import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/22 10:43
 * @Description: TODO
 * @Version 1.0
 ***/
//@Mapper
public interface GmTaskMapper {
    /**
     * 获取 待处理的流程
     *
     * @return
     */
//    @Select("")
    List<GmTaskEntity> selectToDo();
}
