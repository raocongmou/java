package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 报关单对象 dec_head
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("dec_head")
public class DecHead extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 报关单号
     */
    @TableField("entryId")
    private String entryId;

    /**
     * 数据中心统一编号(唯一标识一票报关单。首次导入传空值，由系统自动生成并返回客户端。)
     */
    @TableField("seqNo")
    private String seqNo;

    /**
     * 申报单位代码
     */
    @TableField("agentCode")
    private String agentCode;

    /**
     * 申报单位名称
     */
    @TableField("agentName")
    private String agentName;

    /**
     * 批准文号
     */
    @TableField("apprNo")
    private String apprNo;

    /**
     * 提单号
     */
    @TableField("billNo")
    private String billNo;

    /**
     * 合同号
     */
    @TableField("contrNo")
    private String contrNo;

    /**
     * 录入单位代码
     */
    @TableField("copCode")
    private String copCode;

    /**
     * 录入单位名称
     */
    @TableField("copName")
    private String copName;

    /**
     * 主管海关（申报地海关）
     */
    @TableField("customMaster")
    private String customMaster;

    /**
     * 征免性质
     */
    @TableField("cutMode")
    private String cutMode;

    /**
     * 数据来源(空值，预留字段)
     */
    @TableField("dataSource")
    private String dataSource;

    /**
     * 报关/转关关系标志(0：一般报关单；1：转关提前报关单)
     */
    @TableField("declTrnRel")
    private String declTrnRel;

    /**
     * 申报单位检验检疫编码
     */
    @TableField("declCiqCode")
    private String declCiqCode;

    /**
     * 经停港/指运港
     */
    @TableField("distinatePort")
    private String distinatePort;

    /**
     * 报关标志(1：普通报关 ;3：北方转关提前;5：南方转关提前;6：普通报关，运输工具名称以'O'开头，南方H2000直转)
     */
    @TableField("ediId")
    private String ediId;

    /**
     * 报关单类型(0普通报关单，L为带报关单清单的报关单，W无纸报关类型，D既是清单又是无纸报关的情况，M：无纸化通关)
     */
    @TableField("entryType")
    private String entryType;

    /**
     * 入境口岸代码【货物从运输工具卸离的第一个境内口岸】
     */
    @TableField("entyPortCode")
    private String entyPortCode;

    /**
     * 运费币制
     */
    @TableField("feeCurr")
    private String feeCurr;

    /**
     * 运费标志
     */
    @TableField("feeMark")
    private String feeMark;

    /**
     * 运费／率
     */
    @TableField("feeRate")
    private BigDecimal feeRate;

    /**
     * 毛重
     */
    @TableField("grossWet")
    private Long grossWet;

    /**
     * 进出口日期
     */
    @TableField("iEDate")
    private Date iEDate;

    /**
     * 进出口标志。“I”：进口。“E”：出口
     */
    @TableField("iEFlag")
    private String iEFlag;

    /**
     * 进出境关别(需要代码转换)
     */
    @TableField("iEPort")
    private String iEPort;

    /**
     * 录入员名称(导入暂存时，必填)
     */
    @TableField("inputerName")
    private String inputerName;

    /**
     * 保险费币制
     */
    @TableField("insurCurr")
    private String insurCurr;

    /**
     * 保险费标记
     */
    @TableField("insurMark")
    private String insurMark;

    /**
     * 保险费／率
     */
    @TableField("insurRate")
    private BigDecimal insurRate;

    /**
     * 许可证编号
     */
    @TableField("licenseNo")
    private String licenseNo;

    /**
     * 备案号
     */
    @TableField("manualNo")
    private String manualNo;

    /**
     * 净重
     */
    @TableField("netWt")
    private Long netWt;

    /**
     * 备注
     */
    @TableField("noteS")
    private String noteS;

    /**
     * 杂费币制
     */
    @TableField("otherCurr")
    private String otherCurr;

    /**
     * 杂费标志
     */
    @TableField("otherMark")
    private String otherMark;

    /**
     * 杂费／率
     */
    @TableField("otherRate")
    private BigDecimal otherRate;

    /**
     * 消费使用/生产销售单位代码
     */
    @TableField("ownerCode")
    private String ownerCode;

    /**
     * 消费使用/生产销售单位名称
     */
    @TableField("ownerName")
    private String ownerName;

    /**
     * 件数
     */
    @TableField("packNo")
    private Long packNo;

    /**
     * 申报人姓名
     */
    @TableField("partenerID")
    private String partenerID;

    /**
     * 打印日期
     */
    @TableField("pDate")
    private Date pDate;

    /**
     * 预录入编号
     */
    @TableField("preEntryId")
    private String preEntryId;

    /**
     * 风险评估参数
     */
    @TableField("risk")
    private String risk;

    /**
     * 关联单据号(空值，预留字段)
     */
    @TableField("tgdNo")
    private String tgdNo;

    /**
     * 启运国/运抵国（（进口：起运国；出口：运抵国））
     */
    @TableField("tradeCountry")
    private String tradeCountry;

    /**
     * 监管方式
     */
    @TableField("tradeMode")
    private String tradeMode;

    /**
     * 境内收发货人编号(私有通道导入时，必填)
     */
    @TableField("tradeCode")
    private String tradeCode;

    /**
     * 境内收发货人名称(私有通道导入时，必填)
     */
    @TableField("tradeName")
    private String tradeName;

    /**
     * 运输方式代码
     */
    @TableField("trafMode")
    private String trafMode;

    /**
     * 运输工具代码及名称
     */
    @TableField("trafName")
    private String trafName;

    /**
     * 成交方式
     */
    @TableField("transMode")
    private String transMode;

    /**
     * 单据类型(decType)
     */
    @TableField("type")
    private String type;

    /**
     * 录入员IC卡号
     */
    @TableField("typistNo")
    private String typistNo;

    /**
     * 包装类型
     */
    @TableField("wrapType")
    private String wrapType;

    /**
     * 担保验放:1:是；0否
     */
    @TableField("chkSurety")
    private String chkSurety;

    /**
     * 备案清单类型
     */
    @TableField("billType")
    private String billType;

    /**
     * 录入单位统一编码
     */
    @TableField("copCodeScc")
    private String copCodeScc;

    /**
     * 收发货人统一编码
     */
    @TableField("tradeCoScc")
    private String tradeCoScc;

    /**
     * 申报代码统一编码
     */
    @TableField("agentCodeScc")
    private String agentCodeScc;

    /**
     * 消费使用/生产销售单位单位统一编码
     */
    @TableField("ownerCodeScc")
    private String ownerCodeScc;

    /**
     * 承诺事项(1勾选 0-未选 9-空)  (第一位特殊关系确认;第二位价格影响确认;第三位支付特许权使用费确认)
     */
    @TableField("promisItems")
    private String promisItems;

    /**
     * 贸易国别
     */
    @TableField("tradeAreaCode")
    private String tradeAreaCode;

    /**
     * 查验分流
     */
    @TableField("checkFlow")
    private String checkFlow;

    /**
     * 税收征管标记：0-无 1-有
     */
    @TableField("taxAaminMark")
    private String taxAaminMark;

    /**
     * 标记唛码 - 标记及号码【本批货物的标记和号码】
     */
    @TableField("markNo")
    private String markNo;

    /**
     * 启运港代码- 启运港代码【本批货物的启运口岸】
     */
    @TableField("despPortCode")
    private String despPortCode;

    /**
     * 存放地点(货物存放地点【报检时货物的存放地点】)
     */
    @TableField("goodsPlace")
    private String goodsPlace;

    /**
     * B/L号 - 提货单号【本批货物的提货单或出库单号码】
     */
    @TableField("bLNo")
    private String bLNo;

    /**
     * 口岸检验检疫机关-施检机构【对本批货物实施检验检疫的机构】
     */
    @TableField("inspOrgCode")
    private String inspOrgCode;

    /**
     * 特种业务标识
     */
    @TableField("specDeclFlag")
    private String specDeclFlag;

    /**
     * 目的地检验检疫机关 - 目的机构代码【入境货物流向的目的地检验检疫机构】
     */
    @TableField("purpOrgCode")
    private String purpOrgCode;

    /**
     * 启运日期  - 发货日期【本批拟发货的日期】
     */
    @TableField("despDate")
    private Date despDate;

    /**
     * 卸毕日期 -  卸毕日期【本批货物全部卸离运输工具的日期】
     */
    @TableField("cmplDschrgDt")
    private Date cmplDschrgDt;

    /**
     * 关联理由 - 【关联报检号的关联理由】
     */
    @TableField("correlationReasonFlag")
    private String correlationReasonFlag;

    /**
     * 领证机关
     */
    @TableField("vsaOrgCode")
    private String vsaOrgCode;

    /**
     * 原集装箱标识 - 入境原集装箱装载直接到目的机构，【1：是；0：否】
     */
    @TableField("origBoxFlag")
    private String origBoxFlag;

    /**
     * 申报人员姓名
     */
    @TableField("declareName")
    private String declareName;

    /**
     * 无其他包装 -  勾选 0-未选，有其他包装；1：选中，无其他包装。
     */
    @TableField("noOtherPack")
    private String noOtherPack;

    /**
     *  检验检疫受理机关 - 
     */
    @TableField("orgCode")
    private String orgCode;

    /**
     * 境外发货人代码 - 
     */
    @TableField("overseasConsignorCode")
    private String overseasConsignorCode;

    /**
     * 境外收发货人名称
     */
    @TableField("overseasConsignorCname")
    private String overseasConsignorCname;

    /**
     * 境外发货人名称（外文）
     */
    @TableField("overseasConsignorEname")
    private String overseasConsignorEname;

    /**
     * 境外收发货人地址
     */
    @TableField("overseasConsignorAddr")
    private String overseasConsignorAddr;

    /**
     * 境外收货人编码
     */
    @TableField("overseasConsigneeCode")
    private String overseasConsigneeCode;

    /**
     * 境外收货人名称(外文)
     */
    @TableField("overseasConsigneeEname")
    private String overseasConsigneeEname;

    /**
     * 境内收发货人名称（外文）
     */
    @TableField("domesticConsigneeEname")
    private String domesticConsigneeEname;

    /**
     * 关联号码
     */
    @TableField("correlationNo")
    private String correlationNo;

    /**
     * EDI申报备注
     */
    @TableField("ediRemark")
    private String ediRemark;

    /**
     * EDI申报备注2
     */
    @TableField("ediRemark2")
    private String ediRemark2;

    /**
     * 境内收发货人检验检疫编码
     */
    @TableField("tradeCiqCode")
    private String tradeCiqCode;

    /**
     * 消费使用/生产销售单位检验检疫编码
     */
    @TableField("ownerCiqCode")
    private String ownerCiqCode;

    /**
     *  
     */
    @TableField("expdate")
    private Date expdate;

    /**
     *  
     */
    @TableField("containers")
    private String containers;

    /**
     *  
     */
    @TableField("spname")
    private String spname;

    /**
     *  
     */
    @TableField("currency")
    private String currency;

    /**
     *  
     */
    @TableField("amount")
    private BigDecimal amount;

    /**
     *  
     */
    @TableField("ddate")
    private Date ddate;

    /**
     *  
     */
    @TableField("voyageNo")
    private String voyageNo;

    /**
     *  
     */
    @TableField("contaCount")
    private Long contaCount;

    /**
     *  
     */
    @TableField("modifyDate")
    private Date modifyDate;




}
