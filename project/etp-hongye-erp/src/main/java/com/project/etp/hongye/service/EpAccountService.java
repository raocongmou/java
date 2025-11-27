package com.project.etp.hongye.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.etp.hongye.entity.EpAccountsEntity;
import com.project.etp.hongye.exccption.BusinessException;
import com.project.etp.hongye.service.impl.EpAccountsServiceImpl;
import com.project.etp.hongye.util.AjaxResult;
import com.project.etp.hongye.vo.qo.list.EpAccountListQo;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/25 15:12
 * @Description: 费用报销的业务处理逻辑
 * @Version 1.0
 ***/
@Service
public class EpAccountService {

    private final EpAccountsServiceImpl epAccountsServiceImpl;

    public EpAccountService(EpAccountsServiceImpl epAccountsServiceImpl) {
        this.epAccountsServiceImpl = epAccountsServiceImpl;
    }


    public AjaxResult list(EpAccountListQo qo) {
        String createDate = qo.getCreateDate();
        if (!isDate(createDate)) {
            throw new BusinessException("日期格式不对!");
        }
        Page<EpAccountsEntity> epAccountsEntityPage = epAccountsServiceImpl.listPage(qo);
        List<EpAccountsEntity> records = epAccountsEntityPage.getRecords();
        if (CollectionUtils.isEmpty(records)) {
            return AjaxResult.success(0, new ArrayList<>());
        }
        return AjaxResult.success(epAccountsEntityPage.getTotal(), records);
    }

    private boolean isDate(String createDate) {
        return true;
    }
}
