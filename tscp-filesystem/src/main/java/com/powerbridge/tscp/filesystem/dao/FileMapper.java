package com.powerbridge.tscp.filesystem.dao;

import com.powerbridge.tscp.filesystem.entity.FileEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Author wizard
 * @email it.wizard@foxmail.com
 * @Date 2020/9/1 16:17
 * @remark
 **/
@Repository
@Mapper
public interface FileMapper {
    /**
     * 添加一个文件
     *
     * @param fileEntity
     * @return
     */
    int save(@Param("bean") FileEntity fileEntity);

    /**
     * 通过fileId 查询记录
     *
     * @param fileUuId
     * @return
     */
    FileEntity select(@Param("fileUuId") String fileUuId);
}
