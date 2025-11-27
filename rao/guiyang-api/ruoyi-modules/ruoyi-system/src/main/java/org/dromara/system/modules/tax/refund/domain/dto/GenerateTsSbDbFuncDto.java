package org.dromara.system.modules.tax.refund.domain.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 退税申报数据库功能DTO
 */
@Data
public class GenerateTsSbDbFuncDto {
    /**
     * 主键ID
     */
    private Long pkid;

    /**
     * 状态标识（-1：错误；1：出货明细；2：进货明细）
     */
    private Integer flag;

    /**
     * 企业海关代码（长度20）
     */
    private String cocode ;

    /**
     * 企业社会信用统一代码（长度30）
     */
    private String taxno ;

    /**
     * 申报年月（长度10）
     */
    private String sbym ;

    /**
     * 申报批次（长度5）
     */
    private String sbpc ;

    /**
     * 序号（长度10）
     */
    private String xh ;

    /**
     * 关联号（申报年月+流水号+5位的序号+关单商品项号，长度20）
     */
    private String relno ;

    /**
     * 报关单（18位的报关单号+3位的流水号，长度30）
     */
    private String bgd ;

    /**
     * 代理出口货物证明号（长度30）
     */
    private String dlzm ;

    /**
     * 出口发票（长度30）
     */
    private String invno ;

    /**
     * 出口发票商品ID（默认0，暂时不使用此字段）
     */
    private Integer invmid;

    /**
     * 报关单商品项号（长度5）
     */
    private String gno ;

    /**
     * 出口日期
     */
    private LocalDateTime expdate;

    /**
     * 出口商品代码（长度20）
     */
    private String taxcode ;

    /**
     * 出口商品名称（长度255）
     */
    private String taxname ;

    /**
     * 计量单位（长度20）
     */
    private String unit ;

    /**
     * 申报商品代码（长度20）
     */
    private String sbcode ;

    /**
     * 申报商品名称（长度255）
     */
    private String sbname ;

    /**
     * 出口明细：出口数量；进货明细：数量（精度18位，小数6位）
     */
    private BigDecimal qty ;

    /**
     * 出口明细：美元离岸价；进货明细：计税金额（精度18位，小数2位）
     */
    private BigDecimal amt ;

    /**
     * 征税率（%，精度10位，小数4位）
     */
    private BigDecimal sl ;

    /**
     * 退税率（%，精度10位，小数4位）
     */
    private BigDecimal tsl ;

    /**
     * 可退税额（精度18位，小数2位）
     */
    private BigDecimal tsAmt ;

    /**
     * 核销的出口商品美元离岸价（精度18位，小数2位）
     */
    private BigDecimal hxAmt ;

    /**
     * 退（免）税业务类型代码（长度20）
     */
    private String ywlxcode ;

    /**
     * 退（免）税业务类型（长度50）
     */
    private String ywlx ;

    /**
     * 备注（长度255）
     */
    private String notes ;

    /**
     * 国内启运方式（长度30）
     */
    private String qyfs ;

    /**
     * 海关总署认证企业类型（长度30）
     */
    private String qylx ;

    /**
     * 发票代码（长度20）
     */
    private String fpdm ;

    /**
     * 发票号码（长度20）
     */
    private String fpno ;

    /**
     * 供货方纳税人识别号（长度40）
     */
    private String poinvo;

    /**
     * 进项发票商品项号（默认0）
     */
    private Integer detailno;

    /**
     * 税种（V：增值税；C：消费税，长度10）
     */
    private String sz ;

    /**
     * 凭证种类名称（02：增值税专用发票；04：海关进口增值税专用缴款书；05：海关进口消费税专用缴款书；06：出口货物消费税专用缴款书；07：出口货物消费税专用缴款书分割单；08：税收专用缴款书，长度10）
     */
    private String pingzfl ;

    /**
     * 开票日期
     */
    private LocalDateTime kpdate;

    /**
     * 供货方纳税人识别号（长度30）
     */
    private String gftaxno ;

    /**
     * 默认空（长度50）
     */
    private String zyfp ;

    /**
     * 系统消息（长度255）
     */
    private String msg ;


    /**
     * 公司简称
     */
    private String conamejc;
}
