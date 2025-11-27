package org.dromara.system.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import org.dromara.system.domain.HhywImpnotics;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 进口信用证业务对象 hhyw_impnotics
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Data
@AutoMapper(target = HhywImpnotics.class, reverseConvertGenerate = false)
public class HhywImpnoticsBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 申请号
     */
    @NotBlank(message = "申请号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ImpNoticNo;

    /**
     * 进口定单号
     */
    @NotBlank(message = "进口定单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String orderno;

    /**
     * 供货商
     */
    @NotBlank(message = "供货商不能为空", groups = { AddGroup.class, EditGroup.class })
    private String custno;

    /**
     * 供货商英文
     */
    @NotBlank(message = "供货商英文不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamee;

    /**
     * 外商合同号
     */
    @NotBlank(message = "外商合同号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String reltvcontractno;

    /**
     * 公司简称
     */
    @NotBlank(message = "公司简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 合作方编码
     */
    @NotNull(message = "合作方编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeid;

    /**
     * 合作方名称
     */
    @NotBlank(message = "合作方名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String employeename;

    /**
     * 部门
     */
    @NotNull(message = "部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid;

    /**
     * 价格条款
     */
    @NotBlank(message = "价格条款不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dlvterm;

    /**
     * 价格条款港口
     */
    @NotBlank(message = "价格条款港口不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dlvport;

    /**
     * 付款方式
     */
    @NotBlank(message = "付款方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String payterm;

    /**
     * 付款期限
     */
    @NotBlank(message = "付款期限不能为空", groups = { AddGroup.class, EditGroup.class })
    private String expectdays;

    /**
     * 起运国编码
     */
    @NotBlank(message = "起运国编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String countrycode;

    /**
     * 起运国中文名
     */
    @NotBlank(message = "起运国中文名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String countrynamec;

    /**
     * 起运国英文名
     */
    @NotBlank(message = "起运国英文名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String countrynamee;

    /**
     * 运输方式
     */
    @NotBlank(message = "运输方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String shipvia;

    /**
     * 最晚装船期
     */
    @NotNull(message = "最晚装船期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date lastshipdate;

    /**
     * 分批
     */
    @NotBlank(message = "分批不能为空", groups = { AddGroup.class, EditGroup.class })
    private String partialshipment;

    /**
     * 转运
     */
    @NotBlank(message = "转运不能为空", groups = { AddGroup.class, EditGroup.class })
    private String transhipment;

    /**
     * 装运港
     */
    @NotBlank(message = "装运港不能为空", groups = { AddGroup.class, EditGroup.class })
    private String portshipping;

    /**
     * 目的港
     */
    @NotBlank(message = "目的港不能为空", groups = { AddGroup.class, EditGroup.class })
    private String portdesignation;

    /**
     * 进口口岸
     */
    @NotBlank(message = "进口口岸不能为空", groups = { AddGroup.class, EditGroup.class })
    private String exptport;

    /**
     * 转运港
     */
    @NotBlank(message = "转运港不能为空", groups = { AddGroup.class, EditGroup.class })
    private String transshipport;

    /**
     * 币种
     */
    @NotBlank(message = "币种不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * 汇率（美元）
     */
    @NotNull(message = "汇率（美元）不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal exchrate;

    /**
     * 合同金额
     */
    @NotNull(message = "合同金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalprice;

    /**
     * 合同金额美金
     */
    @NotNull(message = "合同金额美金不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalpricea;

    /**
     * 审批状态
     */
    @NotBlank(message = "审批状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String auditstatus;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 业务员
     */
    @NotNull(message = "业务员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long saleperson;

    /**
     * 制单人
     */
    @NotNull(message = "制单人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 制作日期
     */
    @NotNull(message = "制作日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date inputdate;

    /**
     * 行记录ID
     */
    @NotNull(message = "行记录ID不能为空", groups = { EditGroup.class })
    private Long ImpNoticsId;

    /**
     * 进口定单ID
     */
    @NotNull(message = "进口定单ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long impordersid;

    /**
     * 单据类型
     */
    @NotBlank(message = "单据类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Controlb;

    /**
     * 审批人ID
     */
    @NotNull(message = "审批人ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long auditorid;

    /**
     * 审批时间
     */
    @NotNull(message = "审批时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date auditdate;

    /**
     * 单据标识编号
     */
    @NotBlank(message = "单据标识编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objectno;

    /**
     * 折CNY汇率
     */
    @NotNull(message = "折CNY汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal rmbexchrate;

    /**
     * 入库标志
     */
    @NotNull(message = "入库标志不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long rkFlag;

    /**
     * 商品合计数量
     */
    @NotNull(message = "商品合计数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal quantity;

    /**
     * 扩展标记
     */
    @NotNull(message = "扩展标记不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 扩展标记
     */
    @NotNull(message = "扩展标记不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag2;

    /**
     * 扩展标记
     */
    @NotNull(message = "扩展标记不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag3;

    /**
     * 系统日期
     */
    @NotNull(message = "系统日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;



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
    private Integer taxcompleteflag;
    private Date taxcompletedate;
    private Integer payflag;
    private BigDecimal actualpayamount;
    private Date actualpaydate;
    private Integer acceptflag;
    private Date acceptdate;
    private String conform;
    private String controlb;
    private String pdtnamec;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date beginissuedate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endissuedate;


    /** 申请银行（信用证）模糊查询字段 */
    private String appbank;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String beginCriditDate;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String endCriditDate;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String beginExpireddate; // 截止日期开始
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String endExpireddate;   // 截止日期结束
    private String beginAmount;
    private String endAmount;

    private String tenantId;


}
