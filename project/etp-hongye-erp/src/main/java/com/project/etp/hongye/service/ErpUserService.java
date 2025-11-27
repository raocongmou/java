package com.project.etp.hongye.service;

import com.project.etp.hongye.entity.UserHandleOrgEntity;
import com.project.etp.hongye.exccption.BusinessException;
import com.project.etp.hongye.mapper.ErpUserMapper;
import com.project.etp.hongye.util.AjaxResult;
import com.project.etp.hongye.vo.vo.UserHandleOrgVo;
import org.aspectj.weaver.loadtime.Aj;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/22 14:31
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class ErpUserService {

    private final ErpUserMapper erpUserMapper;

    public ErpUserService(ErpUserMapper erpUserMapper) {
        this.erpUserMapper = erpUserMapper;
    }

    /**
     * 获取当前用户可以操作的 平台组织 部门
     *
     * @param userNo
     * @return
     */
    public AjaxResult<List<UserHandleOrgVo>> userOrgInfo(String userNo) {
        List<UserHandleOrgEntity> userHandleOrg = erpUserMapper.getUserHandleOrg(userNo);
        if (CollectionUtils.isEmpty(userHandleOrg)) {
            throw new BusinessException("当前用户没有可以操作的平台公司以及部门!");
        }
        List<UserHandleOrgVo> list = UserHandleOrgVo.convertList(userHandleOrg);
        return AjaxResult.success(list.size(), list);
    }
}
