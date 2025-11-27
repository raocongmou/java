package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeContactBlacklist;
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
 * 非实时结汇客户视图对象 ie_contact_blacklist
 *
 * @author Xsx
 * @date 2025-02-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeContactBlacklist.class)
public class IeContactBlacklistVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @JsonProperty("docid")
    private Long docid;

    /**
     * 类型
     */
    @JsonProperty("doctype")
    private String doctype;


    /**
     * 审批状态
     */
    @ExcelProperty(value = "审批状态")
    @JsonProperty("auditStatusName")
    private String auditStatusName;

    /**
     * 客户名称
     */
    @ExcelProperty(value = "客户名称")
    @JsonProperty("coname")
    private String coname;

    /**
     * 业务员部门
     */
    @JsonProperty("deptid")
    private Long deptid;

    /**
     * 业务员部门名称
     */
    @ExcelProperty(value = "业务员部门名称")
    @JsonProperty("deptName")
    private String deptName;


    /**
     * 业务员名称
     */
    @ExcelProperty(value = "业务员名称")
    @JsonProperty("employeename")
    private String employeename;



    /**
     * 所属团队名称
     */
    @ExcelProperty(value = "所属团队名称")
    @JsonProperty("deptTeam")
    private String deptTeam;



    /**
     * 录入人名称
     */
    @ExcelProperty(value = "录入人名称")
    @JsonProperty("empName")
    private String empName;



    /**
     * 录入日期
     */
    @ExcelProperty(value = "录入日期")
    @JsonProperty("docdate")
    private Date docdate;



    /**
     * 黑名单
     */
    @ExcelProperty(value = "黑名单")
    @JsonProperty("flagName")
    private String flagName;


    /**
     * 黑名单
     */
    @JsonProperty("flag1")
    private Long flag1;


    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;



    /**
     * 录入人
     */
    @JsonProperty("empid")
    private Long empid;





    /**
     * 审批状态
     */
    @JsonProperty("auditstatus")
    private String auditstatus;





    /**
     * 业务员
     */
    @JsonProperty("employeeid")
    private Long employeeid;



    /**
     * 所属团队
     */
    @JsonProperty("teamid")
    private Long teamid;




    /**
     * 限制国家英文名
     */
    @JsonProperty("countrynamee")
    private String countrynamee;
    /**
     * 归属公司简称
     */
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 商品编码
     */
    @JsonProperty("hscode")
    private String hscode;


}
