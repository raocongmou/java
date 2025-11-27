package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.baomidou.mybatisplus.annotation.TableField;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.IeSettlementm;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;





/**
 * 【请填写功能名称】视图对象 ie_settlementM
 *
 * @author Xsx
 * @date 2025-01-21
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeSettlementm.class)
public class IeSettlementmVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long pkid;

    private Long fpkid;

    private String invoiceno;

    private BigDecimal totalmoney;

    private BigDecimal totalmoneystat;

    private BigDecimal settlementmoney;

    private BigDecimal settlementmoneystat;

    private BigDecimal abroadcharge;

    private BigDecimal commision;

    private BigDecimal abroadbankcharge;

    private BigDecimal foreigncurrencypostage;

    private BigDecimal bankcharge;

    private BigDecimal postage;

    private BigDecimal othercharge;

    private BigDecimal negotiatinginterest;

    private BigDecimal enteraccountmoney;

    private Long DeptId;

    private Long groupid;

    private Long empid;

    private String Verifyno;

    private String Pingzz;

    private Long Pingzh;

    private String Acctmon;

    private String Control10;

    private String objectno;

    private String OrderNo;

    private String ContractNo;

    private Date confdate;

    private Long empid1;

    private Long jzflag;

    private BigDecimal jzamountrmb;

    private BigDecimal jzamountyb;

    private BigDecimal exchrate;

    private Long teamid;

}
