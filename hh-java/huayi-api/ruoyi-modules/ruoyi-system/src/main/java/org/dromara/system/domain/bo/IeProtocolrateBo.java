package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeProtocolrate;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 出口协议明细表业务对象 IE_protocolRate
 *
 * @author Xsx
 * @date 2025-01-25
 */
@Data
@AutoMapper(target = IeProtocolrate.class, reverseConvertGenerate = false)
public class IeProtocolrateBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    private Long ProRateid;

    private Long protocolID;

    /**
     * 退税率%
     */
    private Long DTRA;

    /**
     * 汇比
     */
    private Long OtherRate;

    /**
     * 征税率%
     */
    private Long atr;



}
