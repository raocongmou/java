package com.project.etp.hongye.mapper;

import com.project.etp.hongye.entity.UserHandleOrgEntity;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/22 14:48
 * @Description: TODO
 * @Version 1.0
 ***/
@SpringBootTest
@RunWith(SpringRunner.class)
public class UserHandleTest {
    @Autowired
    private ErpUserMapper erpUserMapper;

    @Test
    public void testUserHandle() {
        List<UserHandleOrgEntity> userHandleOrg = erpUserMapper.getUserHandleOrg("");
        System.out.println(userHandleOrg.toString());
    }
}
