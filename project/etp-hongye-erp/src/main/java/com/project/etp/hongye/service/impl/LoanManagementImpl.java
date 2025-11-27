package com.project.etp.hongye.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.etp.hongye.config.Order;
import com.project.etp.hongye.entity.EpAccountsEntity;
import com.project.etp.hongye.entity.LoanManagementEntity;
import com.project.etp.hongye.exccption.BusinessException;
import com.project.etp.hongye.mapper.LoanManagementMapper;
import com.project.etp.hongye.service.PageMapperService;
import com.project.etp.hongye.vo.PageConditionVo;
import com.project.etp.hongye.vo.qo.list.EpAccountListQo;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/21 10:56
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class LoanManagementImpl extends PageMapperService<LoanManagementMapper, LoanManagementEntity> {
    public Page<LoanManagementEntity> listPage(EpAccountListQo qo) {
        Order order = getOrder(qo.getPage());
        PageConditionVo pageConditionVo = qo.getPage();
        Page<LoanManagementEntity> page = new Page<>(pageConditionVo.getPageNum(), pageConditionVo.getPageSize());
        setPageSort(page, order, OrderItem.asc("createDate"));
        QueryWrapper<LoanManagementEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("empNo", qo.getUserNo());
        Page<LoanManagementEntity> page1 = page(page, queryWrapper);
        return page1;
    }
}
