package org.dromara.system.domain.bo;

import org.dromara.system.domain.SysCusHsCodeItems;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * 海关编码申报要素业务对象 sys_cus_hs_code_items
 *
 * @author Xsx
 * @date 2025-02-12
 */
@Data
@AutoMapper(target = SysCusHsCodeItems.class, reverseConvertGenerate = false)
public class SysCusHsCodeItemsBo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long pkid;

    /**
     * 海关编码
     */
    private String hscode;

    /**
     * 元素编码
     */
    private String elementCode;

    /**
     * 行号
     */
    private Long itemid;

    /**
     * 申报要素名称
     */
    private String item;

    /**
     * 标识
     */
    private Long flag;

    /**
     * 必填选项
     */
    private Long need;



}
