package com.project.etp.hongye.mapper;

import com.project.etp.hongye.entity.EpAccountsEntity;
import com.project.etp.hongye.service.impl.EpAccountsServiceImpl;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/25 15:06
 * @Description: TODO
 * @Version 1.0
 ***/
@SpringBootTest
@RunWith(SpringRunner.class)
public class EpAccountsServiceImplTest {
    @Autowired
    private EpAccountsServiceImpl epAccountsServiceImpl;

    @Test
    public void testEpAccount() {
        List<EpAccountsEntity> list = epAccountsServiceImpl.list();
    }


}
