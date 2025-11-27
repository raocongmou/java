package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.IeSettlementd;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;





/**
 * 【请填写功能名称】视图对象 IE_SettlementD
 *
 * @author Xsx
 * @date 2025-01-23
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeSettlementd.class)
public class IeSettlementdVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long Pkdid;

    private Long Fpkid;

    private String invoiceno;

    private BigDecimal totalmoney;

    private BigDecimal totalmoneystat;

    private Long Deptid;

    private String deptname;

    private Long Groupid;

    private Long Employeeid;

    private String employeeno;

    private String employeename;

    private Long Empid;

    private String empname;

    private Date ConfDate;

    private String Flagchar;

    private String Control1;

    private String objectno;

    private String OrderNo;

    private Long teamid;

    private Long empid1;

    private String empid1name;

}
