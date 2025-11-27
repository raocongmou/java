package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywImpnotics1;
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
 * 进口到单辅助视图对象 hhyw_impnotics1
 *
 * @author Xsx
 * @date 2025-09-01
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywImpnotics1.class)
public class HhywImpnotics1Vo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 报关方式
     */
    @ExcelProperty(value = "报关方式")
    @JsonProperty("controlb")
    private String controlb;

    /**
     * 征收性质
     */
    @ExcelProperty(value = "征收性质")
    @JsonProperty("taxproperty")
    private String taxproperty;

    /**
     * 许可证
     */
    @ExcelProperty(value = "许可证")
    @JsonProperty("permissionflag")
    private Long permissionflag;

    /**
     * 许可证编号
     */
    @ExcelProperty(value = "许可证编号")
    @JsonProperty("permissionno")
    private String permissionno;

    /**
     * 报关日期
     */
    @ExcelProperty(value = "报关日期")
    @JsonProperty("issuedate")
    private Date issuedate;

    /**
     * 提单归还日
     */
    @ExcelProperty(value = "提单归还日")
    @JsonProperty("arrivedate")
    private Date arrivedate;

    /**
     * 报关包干费
     */
    @ExcelProperty(value = "报关包干费")
    @JsonProperty("customsfee")
    private Long customsfee;

    /**
     * 报关包干费支付标记
     */
    @ExcelProperty(value = "报关包干费支付标记")
    @JsonProperty("customsfeeflag")
    private Long customsfeeflag;

    /**
     * 保费
     */
    @ExcelProperty(value = "保费")
    @JsonProperty("insurancefee")
    private Long insurancefee;

    /**
     * 保费支付标志
     */
    @ExcelProperty(value = "保费支付标志")
    @JsonProperty("insurancefeeflag")
    private Long insurancefeeflag;

    /**
     * 理赔金额
     */
    @ExcelProperty(value = "理赔金额")
    @JsonProperty("insuranceamount")
    private Long insuranceamount;

    /**
     * 货代公司编码
     */
    @ExcelProperty(value = "货代公司编码")
    @JsonProperty("shipplineno")
    private String shipplineno;

    /**
     * 货代公司名称
     */
    @ExcelProperty(value = "货代公司名称")
    @JsonProperty("shippline")
    private String shippline;

    /**
     * 运费
     */
    @ExcelProperty(value = "运费")
    @JsonProperty("shippfee1")
    private Long shippfee1;

    /**
     * 委托书
     */
    @ExcelProperty(value = "委托书")
    @JsonProperty("wtbook")
    private String wtbook;

    /**
     * 免税
     */
    @ExcelProperty(value = "免税")
    @JsonProperty("isnotax")
    private String isnotax;

    /**
     * 报关公司编码
     */
    @ExcelProperty(value = "报关公司编码")
    @JsonProperty("bkno")
    private String bkno;

    /**
     * 报关公司名称
     */
    @ExcelProperty(value = "报关公司名称")
    @JsonProperty("bkname")
    private String bkname;

    /**
     * 保险公司编码
     */
    @ExcelProperty(value = "保险公司编码")
    @JsonProperty("insurno")
    private String insurno;

    /**
     * 保险公司名称
     */
    @ExcelProperty(value = "保险公司名称")
    @JsonProperty("insurconame")
    private String insurconame;


    /**
     * 关联主表ID
     */
    @ExcelProperty(value = "关联主表ID")
    @JsonProperty("impnoticsid")
    private Long impnoticsid;


}
