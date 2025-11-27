package com.project.etp.hongye.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.etp.hongye.config.Order;
import com.project.etp.hongye.entity.BtApplyOrderEntity;
import com.project.etp.hongye.entity.EpAccountsEntity;
import com.project.etp.hongye.mapper.EpAccountsMapper;
import com.project.etp.hongye.service.PageMapperService;
import com.project.etp.hongye.vo.PageConditionVo;
import com.project.etp.hongye.vo.qo.list.EpAccountListQo;
import org.springframework.stereotype.Service;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/25 15:05
 * @Description: 费用报销，数据库操作的service
 * @Version 1.0
 ***/
@Service
public class EpAccountsServiceImpl extends PageMapperService<EpAccountsMapper, EpAccountsEntity> {

    public Page<EpAccountsEntity> listPage(EpAccountListQo qo) {
        Order order = getOrder(qo.getPage());
        PageConditionVo pageConditionVo = qo.getPage();
        Page<EpAccountsEntity> page = new Page<>(pageConditionVo.getPageNum(), pageConditionVo.getPageSize());
        setPageSort(page, order, OrderItem.asc("createDate"));
        QueryWrapper<EpAccountsEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("empNo", qo.getUserNo());
        return page(page, queryWrapper);
    }
}
