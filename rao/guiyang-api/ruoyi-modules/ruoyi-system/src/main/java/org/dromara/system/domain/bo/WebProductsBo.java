package org.dromara.system.domain.bo;

import org.dromara.system.domain.WebProducts;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;
import java.util.Date;

/**
 * 产品主业务对象 web_products
 *
 * @author Xsx
 * @date 2025-10-14
 */
@Data
@AutoMapper(target = WebProducts.class, reverseConvertGenerate = false)
public class WebProductsBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */

    private Long productsId;

    /**
     * 产品名称
     */
    @NotBlank(message = "产品名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productName;

    /**
     * 分类ID（外键，关联 categories.id）
     */
    @NotNull(message = "分类ID（外键，关联 categories.id）不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long categoryId;

    /**
     * 图片地址（字符串路径）
     */
    @NotBlank(message = "图片地址（字符串路径）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String imageUrl;

    /**
     * 企业ID（外键，关联 companies.id）
     */
    @NotNull(message = "企业ID（外键，关联 companies.id）不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long companyId;

    @NotBlank(message = "上传的对应的表模块编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objectno;

    private Date createTime;

    private String categoryName;

    private Integer orderNum;

    private Integer status;


}
