package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeWindcontrolPdt;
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
 * 风控商品大类业务对象 ie_windcontrol_pdt
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Data
@AutoMapper(target = IeWindcontrolPdt.class, reverseConvertGenerate = false)
public class IeWindcontrolPdtBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long pkid;

    /**
     * 风控单ID
     */
    private Long fpkid;

    /**
     * 商品大类编码
     */
    @NotBlank(message = "商品大类编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtclass;

    /**
     * 商品大类名称（中文）
     */
    @NotBlank(message = "商品大类名称（中文）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtnamec;

    /**
     * 商品大类名称（英文）
     */
    @NotBlank(message = "商品大类名称（英文）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtnamee;

    /**
     * 新建时的系统日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date sysdate;



}
