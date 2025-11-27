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
 * 保险险种管理对象 IE_InsurTypeT
 *
 * @author skype
 * @date 2025-03-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_InsurTypeT")
public class IeInsurtypet extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 保险险种
     */
    @TableId(value = "InsurType", type = IdType.INPUT)
    private String InsurType;

    /**
     * 中文名称
     */
    @TableField("InsurTypNameC")
    private String InsurTypNameC;

    /**
     * 英文名称
     */
    @TableField("InsurTypNameE")
    private String InsurTypNameE;

    /**
     * $column.columnComment
     */
    @TableField("Insurgoodrate")
    private BigDecimal Insurgoodrate;

    /**
     * 保险条款说明中文
     */
    @TableField("InsurTermC")
    private String InsurTermC;

    /**
     * 保险条款说明英文
     */
    @TableField("InsurTermE")
    private String InsurTermE;

    /**
     * $column.columnComment
     */
    @TableField("contrla")
    private String contrla;




}
