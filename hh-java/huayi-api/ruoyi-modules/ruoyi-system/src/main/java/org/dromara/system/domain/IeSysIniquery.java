package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * IE_sys_IniQuery查询拼接语句对象 IE_sys_IniQuery
 *
 * @author Xsx
 * @date 2025-01-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_sys_IniQuery")
public class IeSysIniquery extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ObjectNo
     */
    @TableField("ObjectNo")
    private String ObjectNo;

    /**
     * WinType
     */
    @TableField("WinType")
    private String WinType;

    /**
     * Syntax1
     */
    @TableField("Syntax1")
    private String Syntax1;

    /**
     * Syntax2
     */
    @TableField("Syntax2")
    private String Syntax2;

    /**
     * UseFlag
     */
    @TableField("UseFlag")
    private String UseFlag;

    /**
     * Contral
     */
    @TableField("Contral")
    private String Contral;




}
