package org.dromara.system.modules.tax.refund.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.modules.tax.refund.domain.dto.TsJxhw;

import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * ts_jxhw业务对象 ts_jxhw
 *
 * @author xy
 * @date 2025-05-12
 */
@Data
@AutoMapper(target = TsJxhw.class, reverseConvertGenerate = false)
@Builder
public class TsJxhwBo extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long pkid;

    /**
     * 企业海关代码
     */
    @NotBlank(message = "企业海关代码不能为空", groups = {AddGroup.class, EditGroup.class})
    private String cocode;

    /**
     * 企业社会信用统一代码
     */
    @NotBlank(message = "企业社会信用统一代码不能为空", groups = {AddGroup.class, EditGroup.class})
    private String taxno;

    /**
     * 申报年月
     */
    @NotBlank(message = "申报年月不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sbym;

    /**
     * 申报批次
     */
    @NotBlank(message = "申报批次不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sbpc;

    /**
     * 关联号（申报年月+流水号+5位的序号+关单商品项号）
     */
    @NotBlank(message = "关联号（申报年月+流水号+5位的序号+关单商品项号）不能为空", groups = {AddGroup.class, EditGroup.class})
    private String relno;

    /**
     * 序号
     */
    @NotBlank(message = "序号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String xh;

    /**
     * 出口发票号
     */
    @NotBlank(message = "出口发票号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String invno;

    /**
     * 出口发票商品ID（默认0，暂时不使用此字段）
     */
    @NotNull(message = "出口发票商品ID（默认0，暂时不使用此字段）不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long invmid;

    /**
     * 发票代码
     */
    @NotBlank(message = "发票代码不能为空", groups = {AddGroup.class, EditGroup.class})
    private String fpdm;

    /**
     * 发票号码
     */
    @NotBlank(message = "发票号码不能为空", groups = {AddGroup.class, EditGroup.class})
    private String fpno;

    /**
     * 供货方纳税人识别号
     */
    @NotBlank(message = "进货凭证号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String poinvno;

    /**
     * 税种(V：增值税；C：消费税）
     */
    @NotBlank(message = "税种(V：增值税；C：消费税）不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sz;

    /**
     * 凭证种类名称(02：增值税专用发票；04：海关进口增值税专用缴款书；05：海关进口消费税专用缴款书；06：出口货物消费税专用缴款书；07：出口货物消费税专用缴款书分割单；08：税收专用缴款书）
     */
    @NotBlank(message = "凭证种类名称(02：增值税专用发票；04：海关进口增值税专用缴款书；05：海关进口消费税专用缴款书；06：出口货物消费税专用缴款书；07：出口货物消费税专用缴款书分割单；08：税收专用缴款书）不能为空", groups = {AddGroup.class, EditGroup.class})
    private String pingzfl;

    /**
     * 开票日期
     */
    @NotNull(message = "开票日期不能为空", groups = {AddGroup.class, EditGroup.class})
    private LocalDateTime kpdate;

    /**
     * 供货方纳税人识别号
     */
    @NotBlank(message = "供货方纳税人识别号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String gftaxno;

    /**
     * 出口商品代码
     */
    @NotBlank(message = "出口商品代码不能为空", groups = {AddGroup.class, EditGroup.class})
    private String taxcode;

    /**
     * 商品名称
     */
    @NotBlank(message = "商品名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String taxname;

    /**
     * 计量单位
     */
    @NotBlank(message = "计量单位不能为空", groups = {AddGroup.class, EditGroup.class})
    private String unit;

    /**
     * 数量
     */
    @NotNull(message = "数量不能为空", groups = {AddGroup.class, EditGroup.class})
    private BigDecimal qty;

    /**
     * 计税金额
     */
    @NotNull(message = "计税金额不能为空", groups = {AddGroup.class, EditGroup.class})
    private BigDecimal amt;

    /**
     * 征税率（%）
     */
    @NotNull(message = "征税率（%）不能为空", groups = {AddGroup.class, EditGroup.class})
    private BigDecimal sl;

    /**
     * 退税率（%）
     */
    @NotNull(message = "退税率（%）不能为空", groups = {AddGroup.class, EditGroup.class})
    private BigDecimal tsl;

    /**
     * 可退税额
     */
    @NotNull(message = "可退税额不能为空", groups = {AddGroup.class, EditGroup.class})
    private BigDecimal tsAmt;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = {AddGroup.class, EditGroup.class})
    private String notes;

    /**
     * 默认空
     */
    @NotBlank(message = "默认空不能为空", groups = {AddGroup.class, EditGroup.class})
    private String zyfp;

    /**
     * 核销的出口商品美元离岸价
     */
    @NotNull(message = "核销的出口商品美元离岸价不能为空", groups = {AddGroup.class, EditGroup.class})
    private BigDecimal hxAmt;

    /**
     * 出口报关单商品项号
     */
    @NotNull(message = "出口报关单商品项号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String gno;

    /**
     * 进项发票商品项号
     */
    @NotNull(message = "进项发票商品项号不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer detailno;

    /**
     * 实际申报年月
     */
    @NotBlank(message = "实际申报年月不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sbym1;


}
