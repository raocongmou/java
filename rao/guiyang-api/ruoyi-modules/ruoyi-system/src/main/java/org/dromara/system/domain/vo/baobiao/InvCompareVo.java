package org.dromara.system.domain.vo.baobiao;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@ExcelIgnoreUnannotated
public class InvCompareVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 记录ID（自增）
     */
    private Long pkid;

    /**
     * 部门ID
     */
    private Integer deptid;

    /**
     * 部门名称
     */
    private String deptname;

    /**
     * 员工ID
     */
    private Integer employeeid;

    /**
     * 员工编号
     */
    private String employeeno;

    /**
     * 员工姓名
     */
    private String employeename;

    /**
     * 往来单位名称
     */
    private String conamee;

    /**
     * 当前期间金额(原币)
     */
    private BigDecimal totalpricea;

    /**
     * 环比金额(原币)
     */
    private BigDecimal totalpricea11;

    /**
     * 上年同期金额(原币)
     */
    private BigDecimal totalpricea21;

    /**
     * 本年累计金额(原币)
     */
    private BigDecimal totalpricea31;

    /**
     * 上年累计金额(原币)
     */
    private BigDecimal totalpricea32;

    /**
     * 环比增长率(%)
     */
    private BigDecimal rate1;

    /**
     * 同比增长率(%)
     */
    private BigDecimal rate2;

    /**
     * 累计增长率(%)
     */
    private BigDecimal rate3;


}
