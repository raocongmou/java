package com.project.etp.hongye.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.etp.hongye.config.Order;
import com.project.etp.hongye.entity.BtApplyOrderEntity;
import com.project.etp.hongye.entity.IeVatInvoiceImageCheckEntity;
import com.project.etp.hongye.mapper.BtApplyOrderMapper;
import com.project.etp.hongye.service.PageMapperService;
import com.project.etp.hongye.util.AjaxResult;
import com.project.etp.hongye.util.StringUtil;
import com.project.etp.hongye.vo.BusinessTripVo;
import com.project.etp.hongye.vo.PageConditionVo;
import com.project.etp.hongye.vo.qo.list.BusinessTripListQo;
import org.springframework.stereotype.Service;

import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/24 14:23
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class BtApplyOrderServiceImpl extends PageMapperService<BtApplyOrderMapper, BtApplyOrderEntity> {

    public Page<BtApplyOrderEntity> listPage(BusinessTripListQo qo) {
        Order order = getOrder(qo.getPage());
        PageConditionVo pageConditionVo = qo.getPage();
        Page<BtApplyOrderEntity> page = new Page<>(pageConditionVo.getPageNum(), pageConditionVo.getPageSize());
        setPageSort(page, order, OrderItem.asc("createDate"));
        QueryWrapper<BtApplyOrderEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("creator", qo.getUserNo());
        return page(page, queryWrapper);
    }
}
