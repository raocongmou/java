package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 商品大类对象 t_hscode_fl_new
 *
 * @author Xsx
 * @date 2025-01-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("t_hscode_fl_new")
public class THscodeFlNew extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 商品分类名称
     */
    @TableField("type")
    private String type;

    /**
     * 海关编码
     */
    @TableField("hscode")
    private String hscode;

    /**
     * 名字
     */
    @TableField("name")
    private String name;

    /**
     * 主键
     */
    @TableField("pkid")
    private Long pkid;

    /**
     * 编码1
     */
    @TableField("code")
    private String code;




}
