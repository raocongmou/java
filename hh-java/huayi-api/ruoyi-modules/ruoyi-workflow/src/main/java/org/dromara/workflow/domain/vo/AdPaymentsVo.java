package org.dromara.workflow.domain.vo;

import org.dromara.workflow.domain.AdPayments;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 付款单流程审批视图对象 ad_payments
 *
 * @author Xsx
 * @date 2024-11-27
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AdPayments.class)
public class AdPaymentsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态")
    private String status;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long docentry;

    /**
     * 付款单号
     */
    @ExcelProperty(value = "付款单号")
    private String payno;

    /**
     * 应付金额
     */
    @ExcelProperty(value = "应付金额")
    private Long dueamount;


}
