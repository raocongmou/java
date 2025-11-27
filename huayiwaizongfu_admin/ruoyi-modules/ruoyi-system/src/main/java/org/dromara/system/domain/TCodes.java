package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.math.BigDecimal;

import java.io.Serial;

/**
 * 海关基础数据详情对象 t_codes
 *
 * @author Xsx
 * @date 2025-01-09
 */
@Data
@DS("sqlserverdb")
@TableName("t_codes")
public class TCodes {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 编码分类
     */
    @TableField("codeobj")
    private String codeobj;

    /**
     * 编码分类中文备注
     */
    @TableField("codeobjdesc")
    private String codeobjdesc;

    /**
     * 编码值
     */
    @TableField("code")
    private String code;

    /**
     * 中文名称
     */
    @TableField("namec")
    private String namec;

    /**
     * 英文名称
     */
    @TableField("namee")
    private String namee;

    /**
     * 简称
     */
    @TableField("abbr")
    private String abbr;

    /**
     * 编码值1
     */
    @TableField("code1")
    private String code1;

    /**
     * 中文名称1
     */
    @TableField("namec1")
    private String namec1;

    /**
     * 英文名称1
     */
    @TableField("namee1")
    private String namee1;

    /**
     * 简称1
     */
    @TableField("abbr1")
    private String abbr1;

    /**
     * 转换率
     */
    @TableField("rate")
    private BigDecimal rate;

    /**
     * 使用标识符（0废弃，1使用）
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 地区
     */
    @TableField("attr1")
    private String attr1;




}
