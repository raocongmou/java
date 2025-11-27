package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeJesuanPoinvoice;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;





/**
 * 结算单开票信息视图对象 ie_jesuan_poinvoice
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeJesuanPoinvoice.class)
public class IeJesuanPoinvoiceVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("MID")
    private Long MID;

    /**
     * 结算单主键
     */
    @ExcelProperty(value = "结算单主键")
    @JsonProperty("SID")
    private Long SID;

    /**
     * 开票信息编号
     */
    @ExcelProperty(value = "开票信息编号")
    @JsonProperty("poinvoiceno")
    private String poinvoiceno;

    /**
     * 开票时间
     */
    @ExcelProperty(value = "开票时间")
    @JsonProperty("invoicedate")
    private Date invoicedate;

    /**
     * 开票公司
     */
    @ExcelProperty(value = "开票公司")
    @JsonProperty("conamee")
    private String conamee;

    /**
     * 商品编码
     */
    @ExcelProperty(value = "商品编码")
    @JsonProperty("pdtcodec")
    private String pdtcodec;

    /**
     * 金额
     */
    @ExcelProperty(value = "金额")
    @JsonProperty("noteamount")
    private BigDecimal noteamount;

    /**
     * 退税率
     */
    @ExcelProperty(value = "退税率")
    @JsonProperty("dtra")
    private BigDecimal dtra;

    /**
     * 增税率
     */
    @ExcelProperty(value = "增税率")
    @JsonProperty("atr")
    private BigDecimal atr;

    /**
     * 其他费用
     */
    @ExcelProperty(value = "其他费用")
    @JsonProperty("otherrate")
    private BigDecimal otherrate;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("note")
    private String note;


}
