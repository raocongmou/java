package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeVendorsManager;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 启信宝主要人员业务对象 ie_vendors_manager
 *
 * @author Xsx
 * @date 2025-03-04
 */
@Data
@AutoMapper(target = IeVendorsManager.class, reverseConvertGenerate = false)
public class IeVendorsManagerBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long infoid;

    /**
     * eid关联
     */
    private String eid;

    /**
     * 维度
     */
    private String changeTablename;

    /**
     * 类型
     */
    private String changeType;

    /**
     * 是否历史人员（1是，0否）
     */
    private String isHistory;

    /**
     * 职位
     */
    private String jobTitle;

    /**
     * 姓名
     */
    private String name;

    /**
     * 股东出资比例
     */
    private String percent1;

    /**
     * 股东类型
     */
    private String stockType;

    /**
     * 股东总认缴数
     */
    private String totalShouldCapiNew;

    /**
     * 股东总实缴币种
     */
    private String shouldCurrencyUnit;



}
