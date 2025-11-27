package org.dromara.system.domain.bo;

import org.dromara.system.domain.DecHead;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 报关单业务对象 dec_head
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = DecHead.class, reverseConvertGenerate = false)
public class DecHeadBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 报关单号
     */
    @NotBlank(message = "报关单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String entryId;

    /**
     * 数据中心统一编号(唯一标识一票报关单。首次导入传空值，由系统自动生成并返回客户端。)
     */
    @NotBlank(message = "数据中心统一编号(唯一标识一票报关单。首次导入传空值，由系统自动生成并返回客户端。)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String seqNo;

    /**
     * 申报单位代码
     */
    @NotBlank(message = "申报单位代码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String agentCode;

    /**
     * 申报单位名称
     */
    @NotBlank(message = "申报单位名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String agentName;

    /**
     * 批准文号
     */
    @NotBlank(message = "批准文号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String apprNo;

    /**
     * 提单号
     */
    @NotBlank(message = "提单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String billNo;

    /**
     * 合同号
     */
    @NotBlank(message = "合同号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contrNo;

    /**
     * 录入单位代码
     */
    @NotBlank(message = "录入单位代码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String copCode;

    /**
     * 录入单位名称
     */
    @NotBlank(message = "录入单位名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String copName;

    /**
     * 主管海关（申报地海关）
     */
    @NotBlank(message = "主管海关（申报地海关）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String customMaster;

    /**
     * 征免性质
     */
    @NotBlank(message = "征免性质不能为空", groups = { AddGroup.class, EditGroup.class })
    private String cutMode;

    /**
     * 数据来源(空值，预留字段)
     */
    @NotBlank(message = "数据来源(空值，预留字段)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dataSource;

    /**
     * 报关/转关关系标志(0：一般报关单；1：转关提前报关单)
     */
    @NotBlank(message = "报关/转关关系标志(0：一般报关单；1：转关提前报关单)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String declTrnRel;

    /**
     * 申报单位检验检疫编码
     */
    @NotBlank(message = "申报单位检验检疫编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String declCiqCode;

    /**
     * 经停港/指运港
     */
    @NotBlank(message = "经停港/指运港不能为空", groups = { AddGroup.class, EditGroup.class })
    private String distinatePort;

    /**
     * 报关标志(1：普通报关 ;3：北方转关提前;5：南方转关提前;6：普通报关，运输工具名称以'O'开头，南方H2000直转)
     */
    @NotBlank(message = "报关标志(1：普通报关 ;3：北方转关提前;5：南方转关提前;6：普通报关，运输工具名称以'O'开头，南方H2000直转)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ediId;

    /**
     * 报关单类型(0普通报关单，L为带报关单清单的报关单，W无纸报关类型，D既是清单又是无纸报关的情况，M：无纸化通关)
     */
    @NotBlank(message = "报关单类型(0普通报关单，L为带报关单清单的报关单，W无纸报关类型，D既是清单又是无纸报关的情况，M：无纸化通关)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String entryType;

    /**
     * 入境口岸代码【货物从运输工具卸离的第一个境内口岸】
     */
    @NotBlank(message = "入境口岸代码【货物从运输工具卸离的第一个境内口岸】不能为空", groups = { AddGroup.class, EditGroup.class })
    private String entyPortCode;

    /**
     * 运费币制
     */
    @NotBlank(message = "运费币制不能为空", groups = { AddGroup.class, EditGroup.class })
    private String feeCurr;

    /**
     * 运费标志
     */
    @NotBlank(message = "运费标志不能为空", groups = { AddGroup.class, EditGroup.class })
    private String feeMark;

    /**
     * 运费／率
     */
    @NotNull(message = "运费／率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feeRate;

    /**
     * 毛重
     */
    @NotNull(message = "毛重不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long grossWet;

    /**
     * 进出口日期
     */
    @NotNull(message = "进出口日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date iEDate;

    /**
     * 进出口标志。“I”：进口。“E”：出口
     */
    @NotBlank(message = "进出口标志。“I”：进口。“E”：出口不能为空", groups = { AddGroup.class, EditGroup.class })
    private String iEFlag;

    /**
     * 进出境关别(需要代码转换)
     */
    @NotBlank(message = "进出境关别(需要代码转换)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String iEPort;

    /**
     * 录入员名称(导入暂存时，必填)
     */
    @NotBlank(message = "录入员名称(导入暂存时，必填)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String inputerName;

    /**
     * 保险费币制
     */
    @NotBlank(message = "保险费币制不能为空", groups = { AddGroup.class, EditGroup.class })
    private String insurCurr;

    /**
     * 保险费标记
     */
    @NotBlank(message = "保险费标记不能为空", groups = { AddGroup.class, EditGroup.class })
    private String insurMark;

    /**
     * 保险费／率
     */
    @NotNull(message = "保险费／率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal insurRate;

    /**
     * 许可证编号
     */
    @NotBlank(message = "许可证编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String licenseNo;

    /**
     * 备案号
     */
    @NotBlank(message = "备案号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String manualNo;

    /**
     * 净重
     */
    @NotNull(message = "净重不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long netWt;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String noteS;

    /**
     * 杂费币制
     */
    @NotBlank(message = "杂费币制不能为空", groups = { AddGroup.class, EditGroup.class })
    private String otherCurr;

    /**
     * 杂费标志
     */
    @NotBlank(message = "杂费标志不能为空", groups = { AddGroup.class, EditGroup.class })
    private String otherMark;

    /**
     * 杂费／率
     */
    @NotNull(message = "杂费／率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal otherRate;

    /**
     * 消费使用/生产销售单位代码
     */
    @NotBlank(message = "消费使用/生产销售单位代码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ownerCode;

    /**
     * 消费使用/生产销售单位名称
     */
    @NotBlank(message = "消费使用/生产销售单位名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ownerName;

    /**
     * 件数
     */
    @NotNull(message = "件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long packNo;

    /**
     * 申报人姓名
     */
    @NotBlank(message = "申报人姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String partenerID;

    /**
     * 打印日期
     */
    @NotNull(message = "打印日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date pDate;

    /**
     * 预录入编号
     */
    @NotBlank(message = "预录入编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String preEntryId;

    /**
     * 风险评估参数
     */
    @NotBlank(message = "风险评估参数不能为空", groups = { AddGroup.class, EditGroup.class })
    private String risk;

    /**
     * 关联单据号(空值，预留字段)
     */
    @NotBlank(message = "关联单据号(空值，预留字段)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tgdNo;

    /**
     * 启运国/运抵国（（进口：起运国；出口：运抵国））
     */
    @NotBlank(message = "启运国/运抵国（（进口：起运国；出口：运抵国））不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tradeCountry;

    /**
     * 监管方式
     */
    @NotBlank(message = "监管方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tradeMode;

    /**
     * 境内收发货人编号(私有通道导入时，必填)
     */
    @NotBlank(message = "境内收发货人编号(私有通道导入时，必填)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tradeCode;

    /**
     * 境内收发货人名称(私有通道导入时，必填)
     */
    @NotBlank(message = "境内收发货人名称(私有通道导入时，必填)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tradeName;

    /**
     * 运输方式代码
     */
    @NotBlank(message = "运输方式代码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trafMode;

    /**
     * 运输工具代码及名称
     */
    @NotBlank(message = "运输工具代码及名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String trafName;

    /**
     * 成交方式
     */
    @NotBlank(message = "成交方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String transMode;

    /**
     * 单据类型(decType)
     */
    @NotBlank(message = "单据类型(decType)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String type;

    /**
     * 录入员IC卡号
     */
    @NotBlank(message = "录入员IC卡号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String typistNo;

    /**
     * 包装类型
     */
    @NotBlank(message = "包装类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String wrapType;

    /**
     * 担保验放:1:是；0否
     */
    @NotBlank(message = "担保验放:1:是；0否不能为空", groups = { AddGroup.class, EditGroup.class })
    private String chkSurety;

    /**
     * 备案清单类型
     */
    @NotBlank(message = "备案清单类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String billType;

    /**
     * 录入单位统一编码
     */
    @NotBlank(message = "录入单位统一编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String copCodeScc;

    /**
     * 收发货人统一编码
     */
    @NotBlank(message = "收发货人统一编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tradeCoScc;

    /**
     * 申报代码统一编码
     */
    @NotBlank(message = "申报代码统一编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String agentCodeScc;

    /**
     * 消费使用/生产销售单位单位统一编码
     */
    @NotBlank(message = "消费使用/生产销售单位单位统一编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ownerCodeScc;

    /**
     * 承诺事项(1勾选 0-未选 9-空)  (第一位特殊关系确认;第二位价格影响确认;第三位支付特许权使用费确认)
     */
    @NotBlank(message = "承诺事项(1勾选 0-未选 9-空)  (第一位特殊关系确认;第二位价格影响确认;第三位支付特许权使用费确认)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String promisItems;

    /**
     * 贸易国别
     */
    @NotBlank(message = "贸易国别不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tradeAreaCode;

    /**
     * 查验分流
     */
    @NotBlank(message = "查验分流不能为空", groups = { AddGroup.class, EditGroup.class })
    private String checkFlow;

    /**
     * 税收征管标记：0-无 1-有
     */
    @NotBlank(message = "税收征管标记：0-无 1-有不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taxAaminMark;

    /**
     * 标记唛码 - 标记及号码【本批货物的标记和号码】
     */
    @NotBlank(message = "标记唛码 - 标记及号码【本批货物的标记和号码】不能为空", groups = { AddGroup.class, EditGroup.class })
    private String markNo;

    /**
     * 启运港代码- 启运港代码【本批货物的启运口岸】
     */
    @NotBlank(message = "启运港代码- 启运港代码【本批货物的启运口岸】不能为空", groups = { AddGroup.class, EditGroup.class })
    private String despPortCode;

    /**
     * 存放地点(货物存放地点【报检时货物的存放地点】)
     */
    @NotBlank(message = "存放地点(货物存放地点【报检时货物的存放地点】)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String goodsPlace;

    /**
     * B/L号 - 提货单号【本批货物的提货单或出库单号码】
     */
    @NotBlank(message = "B/L号 - 提货单号【本批货物的提货单或出库单号码】不能为空", groups = { AddGroup.class, EditGroup.class })
    private String bLNo;

    /**
     * 口岸检验检疫机关-施检机构【对本批货物实施检验检疫的机构】
     */
    @NotBlank(message = "口岸检验检疫机关-施检机构【对本批货物实施检验检疫的机构】不能为空", groups = { AddGroup.class, EditGroup.class })
    private String inspOrgCode;

    /**
     * 特种业务标识
     */
    @NotBlank(message = "特种业务标识不能为空", groups = { AddGroup.class, EditGroup.class })
    private String specDeclFlag;

    /**
     * 目的地检验检疫机关 - 目的机构代码【入境货物流向的目的地检验检疫机构】
     */
    @NotBlank(message = "目的地检验检疫机关 - 目的机构代码【入境货物流向的目的地检验检疫机构】不能为空", groups = { AddGroup.class, EditGroup.class })
    private String purpOrgCode;

    /**
     * 启运日期  - 发货日期【本批拟发货的日期】
     */
    @NotNull(message = "启运日期  - 发货日期【本批拟发货的日期】不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date despDate;

    /**
     * 卸毕日期 -  卸毕日期【本批货物全部卸离运输工具的日期】
     */
    @NotNull(message = "卸毕日期 -  卸毕日期【本批货物全部卸离运输工具的日期】不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date cmplDschrgDt;

    /**
     * 关联理由 - 【关联报检号的关联理由】
     */
    @NotBlank(message = "关联理由 - 【关联报检号的关联理由】不能为空", groups = { AddGroup.class, EditGroup.class })
    private String correlationReasonFlag;

    /**
     * 领证机关
     */
    @NotBlank(message = "领证机关不能为空", groups = { AddGroup.class, EditGroup.class })
    private String vsaOrgCode;

    /**
     * 原集装箱标识 - 入境原集装箱装载直接到目的机构，【1：是；0：否】
     */
    @NotBlank(message = "原集装箱标识 - 入境原集装箱装载直接到目的机构，【1：是；0：否】不能为空", groups = { AddGroup.class, EditGroup.class })
    private String origBoxFlag;

    /**
     * 申报人员姓名
     */
    @NotBlank(message = "申报人员姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String declareName;

    /**
     * 无其他包装 -  勾选 0-未选，有其他包装；1：选中，无其他包装。
     */
    @NotBlank(message = "无其他包装 -  勾选 0-未选，有其他包装；1：选中，无其他包装。不能为空", groups = { AddGroup.class, EditGroup.class })
    private String noOtherPack;

    /**
     *  检验检疫受理机关 -
     */
    @NotBlank(message = " 检验检疫受理机关 - 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String orgCode;

    /**
     * 境外发货人代码 -
     */
    @NotBlank(message = "境外发货人代码 - 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String overseasConsignorCode;

    /**
     * 境外收发货人名称
     */
    @NotBlank(message = "境外收发货人名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String overseasConsignorCname;

    /**
     * 境外发货人名称（外文）
     */
    @NotBlank(message = "境外发货人名称（外文）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String overseasConsignorEname;

    /**
     * 境外收发货人地址
     */
    @NotBlank(message = "境外收发货人地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String overseasConsignorAddr;

    /**
     * 境外收货人编码
     */
    @NotBlank(message = "境外收货人编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String overseasConsigneeCode;

    /**
     * 境外收货人名称(外文)
     */
    @NotBlank(message = "境外收货人名称(外文)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String overseasConsigneeEname;

    /**
     * 境内收发货人名称（外文）
     */
    @NotBlank(message = "境内收发货人名称（外文）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String domesticConsigneeEname;

    /**
     * 关联号码
     */
    @NotBlank(message = "关联号码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String correlationNo;

    /**
     * EDI申报备注
     */
    @NotBlank(message = "EDI申报备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ediRemark;

    /**
     * EDI申报备注2
     */
    @NotBlank(message = "EDI申报备注2不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ediRemark2;

    /**
     * 境内收发货人检验检疫编码
     */
    @NotBlank(message = "境内收发货人检验检疫编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tradeCiqCode;

    /**
     * 消费使用/生产销售单位检验检疫编码
     */
    @NotBlank(message = "消费使用/生产销售单位检验检疫编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ownerCiqCode;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date expdate;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String containers;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String spname;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currency;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date ddate;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String voyageNo;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long contaCount;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date modifyDate;



}
