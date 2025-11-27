package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 控制台基础数据分类对象 t_middleground_dataobjs
 *
 * @author Xsx
 * @date 2025-08-06
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("t_middleground_dataobjs")
public class TMiddlegroundDataobjs extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableField("pkid")
    private Long pkid;

    /**
     * 编码
     */
    @TableField("dataobj")
    private String dataobj;

    /**
     * 中文名
     */
    @TableField("dataobjname")
    private String dataobjname;

    /**
     * 权限控制
     */
    @TableField("scopeflag")
    private Long scopeflag;

    /**
     * 备注
     */
    @TableField("dataobjdesc")
    private String dataobjdesc;




}
