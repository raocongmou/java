package org.dromara.common.mybatis.service;

import org.apache.dubbo.config.annotation.DubboReference;
import org.dromara.system.api.RemoteUserService;
import org.dromara.system.api.model.LoginUser;
import org.springframework.stereotype.Service;

@Service("myDataPermissionsService")
public class MyDataPermissionsService {
    @DubboReference
    protected RemoteUserService remoteUserService;
    public void getDataPermissions(){
        LoginUser userInfo = remoteUserService.getUserInfo(1L, "00000");
        System.out.println("获取的用户信息:"+userInfo);
    }
}
