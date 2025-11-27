package org.dromara.system.domain;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public class ErpImWareInRefOrderItem {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 申请号
     */
    @ExcelProperty(value = "申请号")
    @JsonProperty("ImpNoticNo")
    private String ImpNoticNo;

    /**
     * 进口定单号
     */
    @ExcelProperty(value = "进口定单号")
    @JsonProperty("orderno")
    private String orderno;

    /**
     * 供货商
     */
    @ExcelProperty(value = "供货商")
    @JsonProperty("custno")
    private String custno;

    /**
     * 供货商英文
     */
    @ExcelProperty(value = "供货商英文")
    @JsonProperty("conamee")
    private String conamee;

    /**
     * 外商合同号
     */
    @ExcelProperty(value = "外商合同号")
    @JsonProperty("reltvcontractno")
    private String reltvcontractno;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 合作方编码
     */
    @ExcelProperty(value = "合作方编码")
    @JsonProperty("employeeid")
    private Long employeeid;

    /**
     * 合作方名称
     */
    @ExcelProperty(value = "合作方名称")
    @JsonProperty("employeename")
    private String employeename;

    /**
     * 部门
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("deptid")
    private Long deptid;

    /**
     * 价格条款
     */
    @ExcelProperty(value = "价格条款")
    @JsonProperty("dlvterm")
    private String dlvterm;

    /**
     * 价格条款港口
     */
    @ExcelProperty(value = "价格条款港口")
    @JsonProperty("dlvport")
    private String dlvport;

    /**
     * 付款方式
     */
    @ExcelProperty(value = "付款方式")
    @JsonProperty("payterm")
    private String payterm;

    /**
     * 付款期限
     */
    @ExcelProperty(value = "付款期限")
    @JsonProperty("expectdays")
    private String expectdays;

    /**
     * 起运国编码
     */
    @ExcelProperty(value = "起运国编码")
    @JsonProperty("countrycode")
    private String countrycode;

    /**
     * 起运国中文名
     */
    @ExcelProperty(value = "起运国中文名")
    @JsonProperty("countrynamec")
    private String countrynamec;

    /**
     * 起运国英文名
     */
    @ExcelProperty(value = "起运国英文名")
    @JsonProperty("countrynamee")
    private String countrynamee;

    /**
     * 运输方式
     */
    @ExcelProperty(value = "运输方式")
    @JsonProperty("shipvia")
    private String shipvia;

    /**
     * 最晚装船期
     */
    @ExcelProperty(value = "最晚装船期")
    @JsonProperty("lastshipdate")
    private Date lastshipdate;

    /**
     * 分批
     */
    @ExcelProperty(value = "分批")
    @JsonProperty("partialshipment")
    private String partialshipment;

    /**
     * 转运
     */
    @ExcelProperty(value = "转运")
    @JsonProperty("transhipment")
    private String transhipment;

    /**
     * 装运港
     */
    @ExcelProperty(value = "装运港")
    @JsonProperty("portshipping")
    private String portshipping;

    /**
     * 目的港
     */
    @ExcelProperty(value = "目的港")
    @JsonProperty("portdesignation")
    private String portdesignation;

    /**
     * 进口口岸
     */
    @ExcelProperty(value = "进口口岸")
    @JsonProperty("exptport")
    private String exptport;

    /**
     * 转运港
     */
    @ExcelProperty(value = "转运港")
    @JsonProperty("transshipport")
    private String transshipport;

    /**
     * 币种
     */
    @ExcelProperty(value = "币种")
    @JsonProperty("currencycode")
    private String currencycode;

    /**
     * 汇率（美元）
     */
    @ExcelProperty(value = "汇率", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "美=元")
    @JsonProperty("exchrate")
    private BigDecimal exchrate;

    /**
     * 合同金额
     */
    @ExcelProperty(value = "合同金额")
    @JsonProperty("totalprice")
    private BigDecimal totalprice;

    /**
     * 合同金额美金
     */
    @ExcelProperty(value = "合同金额美金")
    @JsonProperty("totalpricea")
    private BigDecimal totalpricea;

    /**
     * 审批状态
     */
    @ExcelProperty(value = "审批状态")
    @JsonProperty("auditstatus")
    private String auditstatus;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 业务员
     */
    @ExcelProperty(value = "业务员")
    @JsonProperty("saleperson")
    private Long saleperson;

    /**
     * 制单人
     */
    @ExcelProperty(value = "制单人")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 制作日期
     */
    @ExcelProperty(value = "制作日期")
    @JsonProperty("inputdate")
    private Date inputdate;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("ImpNoticsId")
    private Long ImpNoticsId;

    /**
     * 进口定单ID
     */
    @ExcelProperty(value = "进口定单ID")
    @JsonProperty("impordersid")
    private Long impordersid;

    /**
     * 单据类型
     */
    @ExcelProperty(value = "单据类型")
    @JsonProperty("Controlb")
    private String Controlb;

    /**
     * 审批人ID
     */
    @ExcelProperty(value = "审批人ID")
    @JsonProperty("auditorid")
    private Long auditorid;

    /**
     * 审批时间
     */
    @ExcelProperty(value = "审批时间")
    @JsonProperty("auditdate")
    private Date auditdate;

    /**
     * 单据标识编号
     */
    @ExcelProperty(value = "单据标识编号")
    @JsonProperty("objectno")
    private String objectno;

    /**
     * 折CNY汇率
     */
    @ExcelProperty(value = "折CNY汇率")
    @JsonProperty("rmbexchrate")
    private BigDecimal rmbexchrate;

    /**
     * 入库标志
     */
    @ExcelProperty(value = "入库标志")
    @JsonProperty("rk_flag")
    private Long rkFlag;

    /**
     * 商品合计数量
     */
    @ExcelProperty(value = "商品合计数量")
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * 扩展标记
     */
    @ExcelProperty(value = "扩展标记")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 扩展标记
     */
    @ExcelProperty(value = "扩展标记")
    @JsonProperty("flag2")
    private Long flag2;

    /**
     * 扩展标记
     */
    @ExcelProperty(value = "扩展标记")
    @JsonProperty("flag3")
    private Long flag3;

    private String ordertypeno;
    private String protocolno;
    private String creditno;
    private BigDecimal amount;
    private Date issuedate;
    private String ddFlag;
    private BigDecimal payamount;
    private Date paydate;
    private String contracttype;
    private String retchar1;
    private String custdecno;
    private String status;
    private String outvesselname;
    private Date stopdate;
    private String taxcompleteflag;
    private Date taxcompletedate;
    private String payflag;
    private BigDecimal actualpayamount;
    private Date actualpaydate;
    private String acceptflag;
    private Date acceptdate;
    private String conform;

    /**
     * 系统日期
     */
    @ExcelProperty(value = "系统日期")
    @JsonProperty("sysdate")
    private Date sysdate;


    /**
     * 商品iD
     */
    @TableField("pdtid")
    private String pdtid;

    /**
     * 产品号
     */
    @TableField("pdtno1")
    private String pdtno1;

    /**
     * 海关编码
     */
    @TableField("pdtcodec")
    private String pdtcodec;

    /**
     * 中文品名
     */
    @TableField("pdtnamec")
    private String pdtnamec;

    /**
     * 英文品名
     */
    @TableField("pdtnamee")
    private String pdtnamee;

    /**
     * 规格
     */
    @TableField("spec")
    private String spec;

    /**
     * 单位
     */
    @TableField("uom")
    private String uom;

    /**
     * 单价
     */
    @TableField("unitprice")
    private BigDecimal unitprice;

    /**
     * 美元单价
     */
    @TableField("unitpricea")
    private BigDecimal unitpricea;


    /**
     * 金额
     */
    @TableField("subprice")
    private BigDecimal subprice;

    /**
     * 美元金额
     */
    @TableField("subpricea")
    private BigDecimal subpricea;

    /**
     * 溢装
     */
    @TableField("overage")
    private BigDecimal overage;

    /**
     * 短装
     */
    @TableField("shortage")
    private BigDecimal shortage;

    /**
     * 目的港
     */
    @TableField("portdestination")
    private String portdestination;

    /**
     * 开证情况
     */
    @TableField("kz_flag")
    private String kzFlag;

    /**
     * 备注
     */
    @TableField("comment")
    private String comment;

    /**
     * 行记录ID
     */
    @TableId(value = "impnoticmid", type = IdType.AUTO)
    private Long impnoticmid;

    /**
     * 主表ID
     */
    @TableField("impnoticsid")
    private Long impnoticsid;

    /**
     * 包装转换比
     */
    @TableField("amountps")
    private BigDecimal amountps;

    /**
     * 包装单位
     */
    @TableField("uom1")
    private String uom1;

    /**
     * 件数
     */
    @TableField("pieces")
    private BigDecimal pieces;

    /**
     * 体积
     */
    @TableField("volume")
    private BigDecimal volume;

    /**
     * 毛重

     */
    @TableField("grossweight")
    private BigDecimal grossweight;

    /**
     * 净重
     */
    @TableField("netweight")
    private BigDecimal netweight;

    /**
     * 体积单位
     */
    @TableField("volumeuom")
    private String volumeuom;

    /**
     * 重量单位
     */
    @TableField("weightuom")
    private String weightuom;


    /**
     * 增值税率
     */
    @TableField("atr")
    private BigDecimal atr;

    /**
     * 消费税率
     */
    @TableField("trc")
    private BigDecimal trc;

    /**
     * 关税税率
     */
    @TableField("trcst")
    private BigDecimal trcst;

    /**
     * 增值税
     */
    @TableField("atramount")
    private BigDecimal atramount;

    /**
     * 消费税率
     */
    @TableField("trcamount")
    private BigDecimal trcamount;

    /**
     * 关税税率
     */
    @TableField("trcstamount")
    private BigDecimal trcstamount;

    /**
     * 税额
     */
    @TableField("taxamount")
    private BigDecimal taxamount;

    /**
     * 装船期
     */
    @TableField("shippingdate")
    private Date shippingdate;


    /**
     * 进口定单商品关联ID
     */
    @TableField("ordermid")
    private Long ordermid;

    /**
     * 不含税成本
     */
    @TableField("bhsdj")
    private BigDecimal bhsdj;

    /**
     * 含税成本
     */
    @TableField("hsdj")
    private BigDecimal hsdj;

    /**
     * 入库数量
     */
    @TableField("rk_sl")
    private BigDecimal rkSl;

    /**
     * 入库数量未确认
     */
    @TableField("rk_sl1")
    private BigDecimal rkSl1;

    /**
     * 可入库数量
     */
    @TableField("krk_sl")
    private BigDecimal krkSl;



}
