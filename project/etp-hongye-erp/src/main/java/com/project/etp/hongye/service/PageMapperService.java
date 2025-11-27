package com.project.etp.hongye.service;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.google.common.base.CaseFormat;
import com.google.common.collect.Lists;
import com.project.etp.hongye.config.Order;
import com.project.etp.hongye.exccption.BusinessException;
import com.project.etp.hongye.exccption.HongYeExceptionCode;
import com.project.etp.hongye.vo.PageConditionVo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StringUtils;

import java.util.Objects;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/4 14:02
 * @Description: 分页的service
 * @Version 1.0
 ***/
public abstract class PageMapperService<M extends BaseMapper<T>, T> extends MapperService<M, T> {

    private static final Logger log = LoggerFactory.getLogger(PageMapperService.class);

    /**
     * 设置分页排序
     *
     * @param page         分页
     * @param pageOrder    分页排序
     * @param defaultOrder 默认排序
     */
    protected void setPageSort(Page<?> page, Order pageOrder, OrderItem defaultOrder) {
        setPageSort(page, null, pageOrder, defaultOrder);
    }


    /**
     * 设置分页排序
     *
     * @param page         分页参数
     * @param tableAlias   表别名
     * @param pageOrder    分页排序
     * @param defaultOrder 默认排序
     */
    protected void setPageSort(Page<?> page, String tableAlias, Order pageOrder, OrderItem defaultOrder) {
        if (null == pageOrder) {
            page.setOrders(Lists.newArrayList(defaultOrder));
            return;
        }
        String fieldName = CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, pageOrder.getProperty());
        if (!StringUtils.isEmpty(tableAlias)) {
            fieldName = tableAlias + fieldName;
        }
        if (log.isDebugEnabled()) {
            log.debug("page order, property[{}], fieldName[{}], isAsc[{}]", pageOrder.getProperty(), fieldName, pageOrder.isAsc());
        }
        if (pageOrder.isAsc()) {
            page.setOrders(Lists.newArrayList(OrderItem.asc(fieldName)));
        } else {
            page.setOrders(Lists.newArrayList(OrderItem.desc(fieldName)));
        }
    }

    protected Order getOrder(PageConditionVo pageCondition) {
        if (Objects.isNull(pageCondition)) {
            throw new BusinessException(HongYeExceptionCode.QUERY_LIST_PAGE_ORDER);
        }

        String sortType = pageCondition.getSortType();
        String pageSort = pageCondition.getPageSort ();
        if (sortType.equalsIgnoreCase(Order.DIRECTION_DESC)) {
            return Order.desc(pageSort);
        }
        return Order.asc(pageSort);

    }


}
