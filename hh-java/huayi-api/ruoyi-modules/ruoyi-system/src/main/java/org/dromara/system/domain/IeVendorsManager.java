package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 启信宝主要人员对象 ie_vendors_manager
 *
 * @author Xsx
 * @date 2025-03-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_vendors_manager")
public class IeVendorsManager extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableField("infoid")
    private Long infoid;

    /**
     * eid关联
     */
    @TableField("eid")
    private String eid;

    /**
     * 维度
     */
    @TableField("changeTablename")
    private String changeTablename;

    /**
     * 类型
     */
    @TableField("changeType")
    private String changeType;

    /**
     * 是否历史人员（1是，0否）
     */
    @TableField("is_history")
    private String isHistory;

    /**
     * 职位
     */
    @TableField("job_title")
    private String jobTitle;

    /**
     * 姓名
     */
    @TableField("name")
    private String name;

    /**
     * 股东出资比例
     */
    @TableField("percent1")
    private String percent1;

    /**
     * 股东类型
     */
    @TableField("stock_type")
    private String stockType;

    /**
     * 股东总认缴数
     */
    @TableField("total_should_capi_new")
    private String totalShouldCapiNew;

    /**
     * 股东总实缴币种
     */
    @TableField("should_currency_unit")
    private String shouldCurrencyUnit;




}
