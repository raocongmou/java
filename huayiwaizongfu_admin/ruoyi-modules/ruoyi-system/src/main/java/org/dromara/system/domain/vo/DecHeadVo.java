package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.DecHead;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


/**
 * 报关单视图对象 dec_head
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = DecHead.class)
public class DecHeadVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 报关单号
     */
    @ExcelProperty(value = "报关单号")
    @JsonProperty("entryId")
    private String entryId;

    /**
     * 数据中心统一编号(唯一标识一票报关单。首次导入传空值，由系统自动生成并返回客户端。)
     */
    @ExcelProperty(value = "数据中心统一编号(唯一标识一票报关单。首次导入传空值，由系统自动生成并返回客户端。)")
    @JsonProperty("seqNo")
    private String seqNo;

    /**
     * 申报单位代码
     */
    @ExcelProperty(value = "申报单位代码")
    @JsonProperty("agentCode")
    private String agentCode;

    /**
     * 申报单位名称
     */
    @ExcelProperty(value = "申报单位名称")
    @JsonProperty("agentName")
    private String agentName;

    /**
     * 批准文号
     */
    @ExcelProperty(value = "批准文号")
    @JsonProperty("apprNo")
    private String apprNo;

    /**
     * 提单号
     */
    @ExcelProperty(value = "提单号")
    @JsonProperty("billNo")
    private String billNo;

    /**
     * 合同号
     */
    @ExcelProperty(value = "合同号")
    @JsonProperty("contrNo")
    private String contrNo;

    /**
     * 录入单位代码
     */
    @ExcelProperty(value = "录入单位代码")
    @JsonProperty("copCode")
    private String copCode;

    /**
     * 录入单位名称
     */
    @ExcelProperty(value = "录入单位名称")
    @JsonProperty("copName")
    private String copName;

    /**
     * 主管海关（申报地海关）
     */
    @ExcelProperty(value = "主管海关", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "申=报地海关")
    @JsonProperty("customMaster")
    private String customMaster;

    /**
     * 征免性质
     */
    @ExcelProperty(value = "征免性质")
    @JsonProperty("cutMode")
    private String cutMode;

    /**
     * 数据来源(空值，预留字段)
     */
    @ExcelProperty(value = "数据来源(空值，预留字段)")
    @JsonProperty("dataSource")
    private String dataSource;

    /**
     * 报关/转关关系标志(0：一般报关单；1：转关提前报关单)
     */
    @ExcelProperty(value = "报关/转关关系标志(0：一般报关单；1：转关提前报关单)")
    @JsonProperty("declTrnRel")
    private String declTrnRel;

    /**
     * 申报单位检验检疫编码
     */
    @ExcelProperty(value = "申报单位检验检疫编码")
    @JsonProperty("declCiqCode")
    private String declCiqCode;

    /**
     * 经停港/指运港
     */
    @ExcelProperty(value = "经停港/指运港")
    @JsonProperty("distinatePort")
    private String distinatePort;

    /**
     * 报关标志(1：普通报关 ;3：北方转关提前;5：南方转关提前;6：普通报关，运输工具名称以'O'开头，南方H2000直转)
     */
    @ExcelProperty(value = "报关标志(1：普通报关 ;3：北方转关提前;5：南方转关提前;6：普通报关，运输工具名称以'O'开头，南方H2000直转)")
    @JsonProperty("ediId")
    private String ediId;

    /**
     * 报关单类型(0普通报关单，L为带报关单清单的报关单，W无纸报关类型，D既是清单又是无纸报关的情况，M：无纸化通关)
     */
    @ExcelProperty(value = "报关单类型(0普通报关单，L为带报关单清单的报关单，W无纸报关类型，D既是清单又是无纸报关的情况，M：无纸化通关)")
    @JsonProperty("entryType")
    private String entryType;

    /**
     * 入境口岸代码【货物从运输工具卸离的第一个境内口岸】
     */
    @ExcelProperty(value = "入境口岸代码【货物从运输工具卸离的第一个境内口岸】")
    @JsonProperty("entyPortCode")
    private String entyPortCode;

    /**
     * 运费币制
     */
    @ExcelProperty(value = "运费币制")
    @JsonProperty("feeCurr")
    private String feeCurr;

    /**
     * 运费标志
     */
    @ExcelProperty(value = "运费标志")
    @JsonProperty("feeMark")
    private String feeMark;

    /**
     * 运费／率
     */
    @ExcelProperty(value = "运费／率")
    @JsonProperty("feeRate")
    private BigDecimal feeRate;

    /**
     * 毛重
     */
    @ExcelProperty(value = "毛重")
    @JsonProperty("grossWet")
    private Long grossWet;

    /**
     * 进出口日期
     */
    @ExcelProperty(value = "进出口日期")
    @JsonProperty("iEDate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date iEDate;

    /**
     * 进出口标志。“I”：进口。“E”：出口
     */
    @ExcelProperty(value = "进出口标志。“I”：进口。“E”：出口")
    @JsonProperty("iEFlag")
    private String iEFlag;

    /**
     * 进出境关别(需要代码转换)
     */
    @ExcelProperty(value = "进出境关别(需要代码转换)")
    @JsonProperty("iEPort")
    private String iEPort;

    /**
     * 录入员名称(导入暂存时，必填)
     */
    @ExcelProperty(value = "录入员名称(导入暂存时，必填)")
    @JsonProperty("inputerName")
    private String inputerName;

    /**
     * 保险费币制
     */
    @ExcelProperty(value = "保险费币制")
    @JsonProperty("insurCurr")
    private String insurCurr;

    /**
     * 保险费标记
     */
    @ExcelProperty(value = "保险费标记")
    @JsonProperty("insurMark")
    private String insurMark;

    /**
     * 保险费／率
     */
    @ExcelProperty(value = "保险费／率")
    @JsonProperty("insurRate")
    private BigDecimal insurRate;

    /**
     * 许可证编号
     */
    @ExcelProperty(value = "许可证编号")
    @JsonProperty("licenseNo")
    private String licenseNo;

    /**
     * 备案号
     */
    @ExcelProperty(value = "备案号")
    @JsonProperty("manualNo")
    private String manualNo;

    /**
     * 净重
     */
    @ExcelProperty(value = "净重")
    @JsonProperty("netWt")
    private Long netWt;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("noteS")
    private String noteS;

    /**
     * 杂费币制
     */
    @ExcelProperty(value = "杂费币制")
    @JsonProperty("otherCurr")
    private String otherCurr;

    /**
     * 杂费标志
     */
    @ExcelProperty(value = "杂费标志")
    @JsonProperty("otherMark")
    private String otherMark;

    /**
     * 杂费／率
     */
    @ExcelProperty(value = "杂费／率")
    @JsonProperty("otherRate")
    private BigDecimal otherRate;

    /**
     * 消费使用/生产销售单位代码
     */
    @ExcelProperty(value = "消费使用/生产销售单位代码")
    @JsonProperty("ownerCode")
    private String ownerCode;

    /**
     * 消费使用/生产销售单位名称
     */
    @ExcelProperty(value = "消费使用/生产销售单位名称")
    @JsonProperty("ownerName")
    private String ownerName;

    /**
     * 件数
     */
    @ExcelProperty(value = "件数")
    @JsonProperty("packNo")
    private Long packNo;

    /**
     * 申报人姓名
     */
    @ExcelProperty(value = "申报人姓名")
    @JsonProperty("partenerID")
    private String partenerID;

    /**
     * 打印日期
     */
    @ExcelProperty(value = "打印日期")
    @JsonProperty("pDate")
    private Date pDate;

    /**
     * 预录入编号
     */
    @ExcelProperty(value = "预录入编号")
    @JsonProperty("preEntryId")
    private String preEntryId;

    /**
     * 风险评估参数
     */
    @ExcelProperty(value = "风险评估参数")
    @JsonProperty("risk")
    private String risk;

    /**
     * 关联单据号(空值，预留字段)
     */
    @ExcelProperty(value = "关联单据号(空值，预留字段)")
    @JsonProperty("tgdNo")
    private String tgdNo;

    /**
     * 启运国/运抵国（（进口：起运国；出口：运抵国））
     */
    @ExcelProperty(value = "启运国/运抵国", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "（=进口：起运国；出口：运抵国")
    @JsonProperty("tradeCountry")
    private String tradeCountry;

    /**
     * 监管方式
     */
    @ExcelProperty(value = "监管方式")
    @JsonProperty("tradeMode")
    private String tradeMode;

    /**
     * 境内收发货人编号(私有通道导入时，必填)
     */
    @ExcelProperty(value = "境内收发货人编号(私有通道导入时，必填)")
    @JsonProperty("tradeCode")
    private String tradeCode;

    /**
     * 境内收发货人名称(私有通道导入时，必填)
     */
    @ExcelProperty(value = "境内收发货人名称(私有通道导入时，必填)")
    @JsonProperty("tradeName")
    private String tradeName;

    /**
     * 运输方式代码
     */
    @ExcelProperty(value = "运输方式代码")
    @JsonProperty("trafMode")
    private String trafMode;

    /**
     * 运输工具代码及名称
     */
    @ExcelProperty(value = "运输工具代码及名称")
    @JsonProperty("trafName")
    private String trafName;

    /**
     * 成交方式
     */
    @ExcelProperty(value = "成交方式")
    @JsonProperty("transMode")
    private String transMode;

    /**
     * 单据类型(decType)
     */
    @ExcelProperty(value = "单据类型(decType)")
    @JsonProperty("type")
    private String type;

    /**
     * 录入员IC卡号
     */
    @ExcelProperty(value = "录入员IC卡号")
    @JsonProperty("typistNo")
    private String typistNo;

    /**
     * 包装类型
     */
    @ExcelProperty(value = "包装类型")
    @JsonProperty("wrapType")
    private String wrapType;

    /**
     * 担保验放:1:是；0否
     */
    @ExcelProperty(value = "担保验放:1:是；0否")
    @JsonProperty("chkSurety")
    private String chkSurety;

    /**
     * 备案清单类型
     */
    @ExcelProperty(value = "备案清单类型")
    @JsonProperty("billType")
    private String billType;

    /**
     * 录入单位统一编码
     */
    @ExcelProperty(value = "录入单位统一编码")
    @JsonProperty("copCodeScc")
    private String copCodeScc;

    /**
     * 收发货人统一编码
     */
    @ExcelProperty(value = "收发货人统一编码")
    @JsonProperty("tradeCoScc")
    private String tradeCoScc;

    /**
     * 申报代码统一编码
     */
    @ExcelProperty(value = "申报代码统一编码")
    @JsonProperty("agentCodeScc")
    private String agentCodeScc;

    /**
     * 消费使用/生产销售单位单位统一编码
     */
    @ExcelProperty(value = "消费使用/生产销售单位单位统一编码")
    @JsonProperty("ownerCodeScc")
    private String ownerCodeScc;

    /**
     * 承诺事项(1勾选 0-未选 9-空)  (第一位特殊关系确认;第二位价格影响确认;第三位支付特许权使用费确认)
     */
    @ExcelProperty(value = "承诺事项(1勾选 0-未选 9-空)  (第一位特殊关系确认;第二位价格影响确认;第三位支付特许权使用费确认)")
    @JsonProperty("promisItems")
    private String promisItems;

    /**
     * 贸易国别
     */
    @ExcelProperty(value = "贸易国别")
    @JsonProperty("tradeAreaCode")
    private String tradeAreaCode;

    /**
     * 查验分流
     */
    @ExcelProperty(value = "查验分流")
    @JsonProperty("checkFlow")
    private String checkFlow;

    /**
     * 税收征管标记：0-无 1-有
     */
    @ExcelProperty(value = "税收征管标记：0-无 1-有")
    @JsonProperty("taxAaminMark")
    private String taxAaminMark;

    /**
     * 标记唛码 - 标记及号码【本批货物的标记和号码】
     */
    @ExcelProperty(value = "标记唛码 - 标记及号码【本批货物的标记和号码】")
    @JsonProperty("markNo")
    private String markNo;

    /**
     * 启运港代码- 启运港代码【本批货物的启运口岸】
     */
    @ExcelProperty(value = "启运港代码- 启运港代码【本批货物的启运口岸】")
    @JsonProperty("despPortCode")
    private String despPortCode;

    /**
     * 存放地点(货物存放地点【报检时货物的存放地点】)
     */
    @ExcelProperty(value = "存放地点(货物存放地点【报检时货物的存放地点】)")
    @JsonProperty("goodsPlace")
    private String goodsPlace;

    /**
     * B/L号 - 提货单号【本批货物的提货单或出库单号码】
     */
    @ExcelProperty(value = "B/L号 - 提货单号【本批货物的提货单或出库单号码】")
    @JsonProperty("bLNo")
    private String bLNo;

    /**
     * 口岸检验检疫机关-施检机构【对本批货物实施检验检疫的机构】
     */
    @ExcelProperty(value = "口岸检验检疫机关-施检机构【对本批货物实施检验检疫的机构】")
    @JsonProperty("inspOrgCode")
    private String inspOrgCode;

    /**
     * 特种业务标识
     */
    @ExcelProperty(value = "特种业务标识")
    @JsonProperty("specDeclFlag")
    private String specDeclFlag;

    /**
     * 目的地检验检疫机关 - 目的机构代码【入境货物流向的目的地检验检疫机构】
     */
    @ExcelProperty(value = "目的地检验检疫机关 - 目的机构代码【入境货物流向的目的地检验检疫机构】")
    @JsonProperty("purpOrgCode")
    private String purpOrgCode;

    /**
     * 启运日期  - 发货日期【本批拟发货的日期】
     */
    @ExcelProperty(value = "启运日期  - 发货日期【本批拟发货的日期】")
    @JsonProperty("despDate")
    private Date despDate;

    /**
     * 卸毕日期 -  卸毕日期【本批货物全部卸离运输工具的日期】
     */
    @ExcelProperty(value = "卸毕日期 -  卸毕日期【本批货物全部卸离运输工具的日期】")
    @JsonProperty("cmplDschrgDt")
    private Date cmplDschrgDt;

    /**
     * 关联理由 - 【关联报检号的关联理由】
     */
    @ExcelProperty(value = "关联理由 - 【关联报检号的关联理由】")
    @JsonProperty("correlationReasonFlag")
    private String correlationReasonFlag;

    /**
     * 领证机关
     */
    @ExcelProperty(value = "领证机关")
    @JsonProperty("vsaOrgCode")
    private String vsaOrgCode;

    /**
     * 原集装箱标识 - 入境原集装箱装载直接到目的机构，【1：是；0：否】
     */
    @ExcelProperty(value = "原集装箱标识 - 入境原集装箱装载直接到目的机构，【1：是；0：否】")
    @JsonProperty("origBoxFlag")
    private String origBoxFlag;

    /**
     * 申报人员姓名
     */
    @ExcelProperty(value = "申报人员姓名")
    @JsonProperty("declareName")
    private String declareName;

    /**
     * 无其他包装 -  勾选 0-未选，有其他包装；1：选中，无其他包装。
     */
    @ExcelProperty(value = "无其他包装 -  勾选 0-未选，有其他包装；1：选中，无其他包装。")
    @JsonProperty("noOtherPack")
    private String noOtherPack;

    /**
     * 检验检疫受理机关 -
     */
    @ExcelProperty(value = " 检验检疫受理机关 - ")
    @JsonProperty("orgCode")
    private String orgCode;

    /**
     * 境外发货人代码 -
     */
    @ExcelProperty(value = "境外发货人代码 - ")
    @JsonProperty("overseasConsignorCode")
    private String overseasConsignorCode;

    /**
     * 境外收发货人名称
     */
    @ExcelProperty(value = "境外收发货人名称")
    @JsonProperty("overseasConsignorCname")
    private String overseasConsignorCname;

    /**
     * 境外发货人名称（外文）
     */
    @ExcelProperty(value = "境外发货人名称", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "外=文")
    @JsonProperty("overseasConsignorEname")
    private String overseasConsignorEname;

    /**
     * 境外收发货人地址
     */
    @ExcelProperty(value = "境外收发货人地址")
    @JsonProperty("overseasConsignorAddr")
    private String overseasConsignorAddr;

    /**
     * 境外收货人编码
     */
    @ExcelProperty(value = "境外收货人编码")
    @JsonProperty("overseasConsigneeCode")
    private String overseasConsigneeCode;

    /**
     * 境外收货人名称(外文)
     */
    @ExcelProperty(value = "境外收货人名称(外文)")
    @JsonProperty("overseasConsigneeEname")
    private String overseasConsigneeEname;

    /**
     * 境内收发货人名称（外文）
     */
    @ExcelProperty(value = "境内收发货人名称", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "外=文")
    @JsonProperty("domesticConsigneeEname")
    private String domesticConsigneeEname;

    /**
     * 关联号码
     */
    @ExcelProperty(value = "关联号码")
    @JsonProperty("correlationNo")
    private String correlationNo;

    /**
     * EDI申报备注
     */
    @ExcelProperty(value = "EDI申报备注")
    @JsonProperty("ediRemark")
    private String ediRemark;

    /**
     * EDI申报备注2
     */
    @ExcelProperty(value = "EDI申报备注2")
    @JsonProperty("ediRemark2")
    private String ediRemark2;

    /**
     * 境内收发货人检验检疫编码
     */
    @ExcelProperty(value = "境内收发货人检验检疫编码")
    @JsonProperty("tradeCiqCode")
    private String tradeCiqCode;

    /**
     * 消费使用/生产销售单位检验检疫编码
     */
    @ExcelProperty(value = "消费使用/生产销售单位检验检疫编码")
    @JsonProperty("ownerCiqCode")
    private String ownerCiqCode;

    /**
     *
     */
    @ExcelProperty(value = " ")
    @JsonProperty("expdate")
    private Date expdate;

    /**
     *
     */
    @ExcelProperty(value = " ")
    @JsonProperty("containers")
    private String containers;

    /**
     *
     */
    @ExcelProperty(value = " ")
    @JsonProperty("spname")
    private String spname;

    /**
     *
     */
    @ExcelProperty(value = " ")
    @JsonProperty("currency")
    private String currency;

    /**
     *
     */
    @ExcelProperty(value = " ")
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     *
     */
    @ExcelProperty(value = " ")
    @JsonProperty("ddate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date ddate;

    /**
     *
     */
    @ExcelProperty(value = " ")
    @JsonProperty("voyageNo")
    private String voyageNo;

    /**
     *
     */
    @ExcelProperty(value = " ")
    @JsonProperty("contaCount")
    private Long contaCount;

    /**
     *
     */
    @ExcelProperty(value = " ")
    @JsonProperty("modifyDate")
    private Date modifyDate;


}
