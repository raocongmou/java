package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeVendorsTax;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 启信宝税务信息业务对象 ie_vendors_tax
 *
 * @author Xsx
 * @date 2025-03-04
 */
@Data
@AutoMapper(target = IeVendorsTax.class, reverseConvertGenerate = false)
public class IeVendorsTaxBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    private Long infoid;

    /**
     * eid关联
     */
    private String eid;

    /**
     * 是否具有一般纳税人资格
     */
    private String hasQualific;

    /**
     * 纳税人资格认定日期
     */
    private Date judgeDate;

    /**
     * 主管税务机关
     */
    private String manageOrgan;

    /**
     * 纳税人资格
     */
    private String qualification;

    /**
     * A级纳税人评定年份
     */
    private String year1;

    /**
     * 维度
     */
    private String changeTablename;

    /**
     * 记录类型（新增）
     */
    private String changeType;



}
