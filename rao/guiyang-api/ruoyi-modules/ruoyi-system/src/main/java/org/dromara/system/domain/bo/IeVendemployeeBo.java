package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeVendemployee;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 国内公司业务员业务对象 IE_VendEmployee
 *
 * @author Xsx
 * @date 2025-03-07
 */
@Data
@AutoMapper(target = IeVendemployee.class, reverseConvertGenerate = false)
public class IeVendemployeeBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 关联国内公司编码
     */
    private String vendorno;

    /**
     * 业务员编码
     */
    private Long employeeid;



}
