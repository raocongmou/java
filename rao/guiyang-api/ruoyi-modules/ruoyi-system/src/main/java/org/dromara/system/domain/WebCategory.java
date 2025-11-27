package org.dromara.system.domain;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.util.Date;

/**
 * 产品分类对象 web_category
 *
 * @author Xsx
 * @date 2025-10-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("web_category")
public class WebCategory extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "category_id", type = IdType.AUTO)
    private Long categoryId;

    /**
     * 分类名称
     */
    @TableField("category_name")
    private String categoryName;


    @DateTimeFormat(pattern = "yyyy-MM-dd") // 用于接收前端参数
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8") // 用于返回前端格式化
    @TableField("createtime")
    private Date createTime;


    @TableField("order_num")
    private Integer orderNum;


    @TableField("status")
    private Integer status;




}
