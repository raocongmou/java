package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.VAdmin;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.system.domain.bo.SysUserBo;

/**
* @author XSX
* @description 针对表【v_admin】的数据库操作Service
* @createDate 2024-12-31 14:50:11
*/
public interface VAdminService extends IService<VAdmin> {

    void getAdmin(JSONObject postData);

    void insertPubOperatorX(SysUserBo user);

    void updatePwd(SysUserBo user);

    boolean checkPubOperatorX(String userName);
}
