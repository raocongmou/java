package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 【请填写功能名称】对象 IE_SettlementD
 *
 * @author Xsx
 * @date 2025-01-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_SettlementD")
public class IeSettlementd extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "Pkdid", type = IdType.AUTO)
    private Long Pkdid;

    private Long Fpkid;

    private String invoiceno;

    private BigDecimal totalmoney;

    private BigDecimal totalmoneystat;

    private Long Deptid;

    private Long Groupid;

    private Long Employeeid;

    private Long Empid;

    @TableField("ConfDate")
    private Date ConfDate;

    private String Flagchar;

    private String Control1;

    private String objectno;

    @TableField("OrderNo")
    private String OrderNo;

    private Long teamid;

    private Long empid1;

}
