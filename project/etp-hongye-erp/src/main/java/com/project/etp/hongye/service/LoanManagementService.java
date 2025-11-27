package com.project.etp.hongye.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.etp.hongye.entity.EpAccountsEntity;
import com.project.etp.hongye.entity.EpSubjectItemEntity;
import com.project.etp.hongye.entity.LoanManagementEntity;
import com.project.etp.hongye.exccption.BusinessException;
import com.project.etp.hongye.service.impl.EpSubjectItemServiceImpl;
import com.project.etp.hongye.service.impl.LoanManagementImpl;
import com.project.etp.hongye.util.AjaxResult;
import com.project.etp.hongye.util.DateUtil;
import com.project.etp.hongye.util.EpSubjectItemUtil;
import com.project.etp.hongye.vo.qo.list.EpAccountListQo;
import com.project.etp.hongye.vo.vo.EpSubjectItemVo;
import com.project.etp.hongye.vo.vo.EpSubjectVo;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/21 10:56
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class LoanManagementService {

    private final LoanManagementImpl loanManagementImpl;

    public LoanManagementService(LoanManagementImpl loanManagementImpl) {
        this.loanManagementImpl = loanManagementImpl;
    }




    public void checkUser(String userNo) {

    }

    public AjaxResult list(EpAccountListQo qo) {
        String createDate = qo.getCreateDate();
        Page<LoanManagementEntity> loanManagementEntityPage = loanManagementImpl.listPage(qo);
        List<LoanManagementEntity> records = loanManagementEntityPage.getRecords();
        if(CollectionUtils.isEmpty(records)) {
            return AjaxResult.success(0, new ArrayList<>());
        }
        return AjaxResult.success(loanManagementEntityPage.getTotal(), records);
    }
}
