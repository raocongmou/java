package org.dromara.workflow.domain.bo;

import org.dromara.workflow.domain.AdCompany;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 服务商审批业务对象 ad_company
 *
 * @author xsx
 * @date 2024-11-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AdCompany.class, reverseConvertGenerate = false)
public class AdCompanyBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 名称
     */
    @NotBlank(message = "名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String title;

    /**
     * 类型
     */
    @NotBlank(message = "类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String type;

    /**
     * 公司地址
     */
    @NotBlank(message = "公司地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String addr;

    /**
     * 联系电话
     */
    @NotBlank(message = "联系电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String mobile;

    /**
     * 金额
     */
    @NotNull(message = "金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private Double a;

}
