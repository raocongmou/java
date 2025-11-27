package com.project.etp.hongye.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.etp.hongye.config.Order;
import com.project.etp.hongye.entity.IeVatInvoiceImageCheckEntity;
import com.project.etp.hongye.mapper.IeVatInvoiceImageCheckMapper;
import com.project.etp.hongye.service.PageMapperService;
import com.project.etp.hongye.util.StringUtil;
import com.project.etp.hongye.vo.PageConditionVo;
import com.project.etp.hongye.vo.qo.VatInvoiceImgListQo;
import org.springframework.stereotype.Service;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/4 10:51
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class IeVatInvoiceImageCheckServiceImpl extends PageMapperService<IeVatInvoiceImageCheckMapper, IeVatInvoiceImageCheckEntity> {

    public Page<IeVatInvoiceImageCheckEntity> selectPage(VatInvoiceImgListQo qo) {
        Order order = getOrder(qo.getPage());
        PageConditionVo pageConditionVo = qo.getPage();
        Page<IeVatInvoiceImageCheckEntity> page = new Page<>(pageConditionVo.getPageNum(), pageConditionVo.getPageSize());
        setPageSort(page, order, OrderItem.asc("authDate"));
        QueryWrapper<IeVatInvoiceImageCheckEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("creator", qo.getCreator())
                .like(StringUtil.notEmpty(qo.getImgNo()), "imgNo", qo.getImgNo());
        return page(page, queryWrapper);
    }
}
