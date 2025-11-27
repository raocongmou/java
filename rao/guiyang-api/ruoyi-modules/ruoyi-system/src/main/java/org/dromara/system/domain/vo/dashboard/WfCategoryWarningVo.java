package org.dromara.system.domain.vo.dashboard;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.AcctCurrencycode;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 内部用户预警信息列表
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Data
@ExcelIgnoreUnannotated
public class WfCategoryWarningVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long pkid;
    private String invno;
    private Date sbdate;
    private Date expdate;
    private String poinvtype;
    private String poinvno;
    private String port;
    private String hscode;
    private String spname;
    private String currency;
    private Double amount;
    private Double amountnt;
    private Integer invdays;
    private String bgdno;
    private Integer empid;
    private String empno;
    private String empname;
    private String vendorno;
    private String vendorname;
    private Integer deptid;
    private String deptname;
    private Integer empid1;
    private String empname1;
    private Integer empid2;
    private String empname2;
    private String coname;
    private Date inputdate;
    private Long objid;
}
