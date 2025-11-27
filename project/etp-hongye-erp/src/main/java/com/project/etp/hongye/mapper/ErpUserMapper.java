package com.project.etp.hongye.mapper;

import com.project.etp.hongye.entity.UserHandleOrgEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/22 14:33
 * @Description: TODO
 * @Version 1.0
 ***/
@Mapper
public interface ErpUserMapper {


    /**
     * 获取当前用户可以操作的平台公司 以及组织
     *
     * @param userNo
     * @return
     */
    List<UserHandleOrgEntity> getUserHandleOrg(@Param("userNo") String userNo);

}
