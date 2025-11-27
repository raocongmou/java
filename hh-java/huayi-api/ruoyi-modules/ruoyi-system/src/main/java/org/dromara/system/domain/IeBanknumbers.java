package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 开户行对象 ie_banknumbers
 *
 * @author Xsx
 * @date 2025-02-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_banknumbers")
public class IeBanknumbers extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value =  "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 开户行
     */
    @TableField("bankname")
    private String bankname;

    /**
     * 联行号
     */
    @TableField("banknum")
    private String banknum;

    /**
     * 录入时间
     */
    @TableField("inputdate")
    private Date inputdate;

    /**
     * 录入人
     */
    @TableField("empid")
    private Long empid;

    /**
     * 是否使用 0是 1否
     */
    @TableField("useflag")
    private Long useflag;




}
