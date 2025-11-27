package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.util.Date;

/**
 * 产品主对象 web_products
 *
 * @author Xsx
 * @date 2025-10-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("web_products")
public class WebProducts extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "productsId", type = IdType.AUTO)
    private Long productsId;

    /**
     * 产品名称
     */
    @TableField("productName")
    private String productName;

    /**
     * 分类ID（外键，关联 categories.id）
     */
    @TableField("categoryId")
    private Long categoryId;

    /**
     * 图片地址（字符串路径）
     */
    @TableField("imageUrl")
    private String imageUrl;

    /**
     * 企业ID（外键，关联 companies.id）
     */
    @TableField("companyId")
    private Long companyId;

    /**
     * 创建时间
     */
    @TableField("createTime")
    private Date createTime;


    @TableField("order_num")
    private Integer orderNum;

    /**
     * 0 未发布  1 已发布
     */
    private Integer status;


}
