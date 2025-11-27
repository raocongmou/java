package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.*;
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
import java.util.List;


/**
 * 进口信用证视图对象 hhyw_impnotics
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywImpnotics.class)
public class HhywImpnoticsVo implements Serializable {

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

    private HhywCriditletter creditList;
    private List<HhywImpnoticm> detailList;
    private List<HhywImpnoticinfo> infoList;
    private HhywImpnotics1 impnotics1;


    private Date beginCriditDate;
    private Date endCriditDate;
    private String empname;

    private String employeeNo;

    private String salepersonName;

    private String deptName;

    private String beginExpireddate; // 截止日期开始

    private String endExpireddate;   // 截止日期结束

    private String criditletterstatus;

    private String tenantId;
}
