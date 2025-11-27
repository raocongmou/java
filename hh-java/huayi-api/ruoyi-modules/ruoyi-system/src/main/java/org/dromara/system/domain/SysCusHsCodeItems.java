package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 海关编码申报要素对象 sys_cus_hs_code_items
 *
 * @author Xsx
 * @date 2025-02-12
 */
@Data
@DS("sqlserverdb")
@TableName("sys_cus_hs_code_items")
public class SysCusHsCodeItems {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 海关编码
     */
    @TableField("hscode")
    private String hscode;

    /**
     * 元素编码
     */
    @TableField("element_code")
    private String elementCode;

    /**
     * 行号
     */
    @TableField("itemid")
    private Long itemid;

    /**
     * 申报要素名称
     */
    @TableField("item")
    private String item;

    /**
     * 标识
     */
    @TableField("flag")
    private Long flag;

    /**
     * 必填选项
     */
    @TableField("need")
    private Long need;




}
