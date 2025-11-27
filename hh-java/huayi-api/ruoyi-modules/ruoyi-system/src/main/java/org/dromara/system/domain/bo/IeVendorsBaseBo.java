package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeVendorsBase;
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
 * 启信宝经营信息业务对象 ie_vendors_base
 *
 * @author Xsx
 * @date 2025-03-05
 */
@Data
@AutoMapper(target = IeVendorsBase.class, reverseConvertGenerate = false)
public class IeVendorsBaseBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    private Long infoid;

    /**
     * 维度
     */
    private String changeTablename;

    /**
     * 类型
     */
    private String changeType;

    /**
     * eid关联
     */
    private String eid;

    /**
     * 公告号
     */
    private String number;

    /**
     * 专利名称
     */
    private String name;

    /**
     * 描述
     */
    private String brief;

    /**
     * 公告日期
     */
    private Date date1;

    /**
     * 专利类型
     */
    private String typeName1;



}
