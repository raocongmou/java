package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.IeCustomers;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


/**
 * 境外客户信息视图对象 ie_customers
 *
 * @author Xsx
 * @date 2025-01-22
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeCustomers.class)
public class IeCustomersVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户编号
     */
    @ExcelProperty(value = "公司号")
    @JsonProperty("custno")
    private String custno;

    /**
     * 英文名
     */
    @ExcelProperty(value = "英文名")
    @JsonProperty("conamee")
    private String conamee;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("abbreviation")
    private String abbreviation;

    /**
     * 英文地址
     */
    @ExcelProperty(value = "英文地址")
    @JsonProperty("coaddre")
    private String coaddre;

    /**
     * 国家英文
     */
    @ExcelProperty(value = "国家英文")
    @JsonProperty("countrye")
    private String countrye;

    /**
     * 国家中文
     */
//    @ExcelProperty(value = "国家中文")
//    @JsonProperty("countryc")
    private String countryc;

    /**
     * 电话
     */
    @ExcelProperty(value = "电话")
    @JsonProperty("phone")
    private String phone;

    /**
     * 传真
     */
    @ExcelProperty(value = "传真")
    @JsonProperty("fax")
    private String fax;

    /**
     * 电子邮件
     */
//    @ExcelProperty(value = "电子邮件")
    @JsonProperty("email")
    private String email;

    /**
     * 移动电话
     */
//    @ExcelProperty(value = "移动电话")
    @JsonProperty("bp")
    private String bp;

    /**
     * 公司名称（中文）
     */
//    @ExcelProperty(value = "公司名称（中文）")
    private String conamec;


    /**
     * 地址（中文）
     */
//    @ExcelProperty(value = "地址（中文）")
    private String coaddrc;

    /**
     * 城市（英文）
     */
    @ExcelProperty(value = "城市（英文）")
    private String citye;

    /**
     * 城市（中文）
     */
//    @ExcelProperty(value = "城市（中文）")
    private String cityc;

    /**
     * 州/省（英文）
     */
    @ExcelProperty(value = "州/省（英文）")
    private String statee;

    /**
     * 州/省（中文）
     */
//    @ExcelProperty(value = "州/省（中文）")
    private String statec;


    /**
     * 邮编
     */
    private String zipcode;

    /**
     * 联系人（英文）
     */
    @ExcelProperty(value = "联系人（英文）")
    private String contacte;

    /**
     * 联系人（中文）
     */
//    @ExcelProperty(value = "联系人（中文）")
    private String contactc;

    /**
     * 职务（英文）
     */
//    @ExcelProperty(value = "职务（英文）")
    private String titlee;

    /**
     * 职务（中文）
     */
//    @ExcelProperty(value = "职务（中文）")
    private String titlec;


    /**
     * 收货人
     */
    private String consignee;

    /**
     * 发票 (废弃)
     */
    private Integer invoices;

    /**
     * 装箱单
     */
    private Integer packinglist;

    /**
     * 有证书
     */
    private String havecertificate;

    /**
     * 证书
     */
    private Integer certificate;

    /**
     * 许可证
     */
    private String licensee;

    /**
     * 类型
     */
    private String type;

    /**
     * 类别
     */
    private String category;

    /**
     * 状态
     */
    private String status;

    /**
     * 销售量
     */
    private BigDecimal salesvol;

    /**
     * 潜在采购
     */
    private BigDecimal potentialpchs;

    /**
     * 市场覆盖
     */
    private String marketcoverage;

    /**
     * 初始联系
     */
    private String initcontact;

    /**
     * 客户类型
     */
    private String custtype;

    /**
     * 信用等级
     */
    private String creditrate;

    /**
     * 信用控制
     */
    private String credithold;

    /**
     * 账户开始日期
     */
    private Date acctstartdate;

    /**
     * 收款
     */
    private String collection;

    /**
     * 客户ID
     */
    private String custid;

    /**
     * 关联子公司
     */
    private String relatedsub;

    /**
     * 税号
     */
    private String taxno;

    /**
     * 账号
     */
    private String accountno;

    /**
     * 开户行
     */
    private String bankname;

    /**
     * 信用额度
     */
    private Integer creditquota;

    /**
     * 法人代表
     */
    private String legalperson;

    /**
     * 分类名称
     */
    private String fenlmc;

    /**
     * 供应商号
     */
    private String spplyno;

    /**
     * 进出口
     */
    private String impexp;

    /**
     * 公司共享（N 不共享 Y 公司共享 D 部门共享）
     */
    private String sharesign;

    /**
     * IP名称
     */
    private String IPName;

    /**
     * 注销（Y 注销 N 未注销）
     */
    private String controlb;

    /**
     * 创建日期
     */
    @ExcelProperty(value = "创建日期")
    @JsonProperty("issuedate")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date issuedate;

    /**
     * 管理员id
     */
    private Integer managerid;

    /**
     * 管理员名字
     */
    @ExcelProperty(value = "管理员")
    private String managerName;

    /**
     * 管理日期
     */
    private Date managedate;

    /**
     * 质检数量
     */
    private Integer qualitynum;

    /**
     * 业务员名字
     */
    @ExcelProperty(value = "业务员")
    private String employeeName;

    /**
     * 业务员id
     */
    private Integer employeeID;

    /**
     * 组ID
     */
    private Integer groupID;

    /**
     * 部门id
     */

    private Integer deptID;

    /**
     * 公司评价
     */
    private String userCommit;

    /**
     * 部门（英文）
     */
//    @ExcelProperty(value = "部门（英文）")
    private String deptnameE;

    /**
     * 部门（中文）
     */
//    @ExcelProperty(value = "部门（中文）")
    private String deptname;


    /**
     * 密码
     */
    private String pwd;

    /**
     * 录入人id
     */
    private Integer empid;

    /**
     * 录入人
     */
    @ExcelProperty(value = "录入人")
    private String empName;

    /**
     * 录入人部门
     */
    private String empDeptName;

    /**
     * 录入人修改（Y 允许修改 N 不允许修改）
     */
    private String mngFlag;

    /**
     * 销售许可
     */
    private String salesLicence;

    /**
     * 注册资本（万USD）
     */
    private BigDecimal registeredCap;

    /**
     * 经营范围
     */
    private String workingArea;

    /**
     * 等级
     */
    private String grade;


}
