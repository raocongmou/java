package org.dromara.system.domain.excelvo;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.IaEmployeex;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 导出excel类 IA_EmployeeX
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Data
@ExcelIgnoreUnannotated
public class IaEmployeexExcelVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long employeeid;
    /**
     * 编号
     */
    private String employeeno;

    /**
     * 用户名
     */
    private String employeename;

    /**
     * Email
     */
    private String classification;

    /**
     * 出生日期
     */
    @DateTimeFormat("yyyy/MM/dd")
    private Date birthday;

    /**
     * 性别  M 男 F 女
     */
    private String sexid;


    public String getSexidtext() {
        return StrUtil.equals(this.sexid,"F") ? "女" : "男";
    }

    private String sexidtext;

    /**
     * 部门名称
     */
    @ExcelProperty(value = "部门", index = 5)
    @JsonProperty("deptname")
    private String deptname;

    /**
     * 所属团队
     */
    @ExcelProperty(value = "所属团队", index = 6)
    @JsonProperty("deptteam")
    private String deptteam;

    /**
     * 类型
     */
    private Long employeetypeid;

    @ExcelProperty(value = "类型", index = 7)
    private String employeetypeidtext;

    /**
     * 关联单证员
     */
    @ExcelProperty(value = "指定单证员", index = 8)
    @JsonProperty("invempname")
    private String invempname;

    /**
     * 关联结算员
     */
    @ExcelProperty(value = "指定结算员", index = 9)
    @JsonProperty("settleempname")
    private String settleempname;

    /**
     * 岗位
     */
    private Long homeaddrid;

    @ExcelProperty(value = "岗位", index = 10)
    private String homeaddridtext;

    /**
     * 学历
     */
    private Long jobpostid;

    @ExcelProperty(value = "学历", index = 11)
    private String jobpostidtext;

    /**
     * 员工状态
     */
    private Long employeestatusid;

    @ExcelProperty(value = "员工状态", index = 12)
    private String employeestatusidtext;

    /**
     * 入职日期
     */
    @ExcelProperty(value = "入职日期", index = 13)
    @DateTimeFormat("yyyy/MM/dd")
    private Date startingdate;

    @ExcelProperty(value = "离职日期", index = 13)
    @DateTimeFormat("yyyy/MM/dd")
    private Date hireddate;

    @ExcelProperty(value = "婚姻状态", index = 14, converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp="1=未婚,2=已婚,3=离异,4=丧偶", separator=",")
    private Long maritalstatus;

    /**
     * 身份证号码
     */
    @ExcelProperty(value = "身份证号码", index = 15)
    private String jgplace;

    /**
     * 住宅电话
     */
    @ExcelProperty(value = "住宅电话", index = 16)
    private String jgdistrict;

    /**
     * 移动电话
     */
    @ExcelProperty(value = "移动电话", index = 17)
    private String shift;

    /**
     * 联系地址
     */
    @ExcelProperty(value = "联系地址", index = 18)
    private String hobby;

    /**
     * 单位名称
     */
    @ExcelProperty(value = "单位名称", index = 19)
    private String weakness;

    /**
     * 协议号
     */
    @ExcelProperty(value = "协议号", index = 20)
    private String jgstreete;

    /**
     * 贸易方式
     */
    @ExcelProperty(value = "贸易方式", index = 21)
    private Long latedayacc;

    /**
     * 员工级别
     */
    @ExcelProperty(value = "员工级别", index = 22)
    private Long birthinfamilyid;

    /**
     * 委托方级别
     */
    private String firstname;

    /**
     *
     */
    private String lastname;

    /**
     *
     */
    private String aliasname;

    /**
     *
     */
    private String englishname;

    /**
     *
     */
    @JsonProperty("jgstateid")
    private Long jgstateid;

    /**
     * 冻结
     */
    @ExcelProperty(value = "冻结")
    @JsonProperty("jgcityid")
    private String jgcityid;

    public String getJgcityidtext() {
        return ObjectUtil.isNotEmpty(this.jgcityid) && Convert.toInt(this.jgcityid) == 1 ? "是" : "否";
    }

    private String jgcityidtext;


    /**
     *
     */
    @JsonProperty("personid")
    private Long personid;

    /**
     *
     */
    @JsonProperty("selfidenid")
    private Long selfidenid;

    /**
     *
     */
    @JsonProperty("deftorgroupid")
    private Long deftorgroupid;

    /**
     *
     */
    @JsonProperty("superiorid")
    private Long superiorid;

    /**
     *
     */
    @JsonProperty("workaddrid")
    private Long workaddrid;

    /**
     * 指定结算员
     */
    @ExcelProperty(value = "指定结算员")
    @JsonProperty("jobdutyid")
    private Long jobdutyid;

    /**
     *
     */
    @JsonProperty("jobtitleid")
    private Long jobtitleid;

    /**
     *
     */
    @JsonProperty("religionid")
    private Long religionid;

    /**
     *
     */
    @JsonProperty("nationalityid")
    private Long nationalityid;

    /**
     * 委托方类型
     */
    @ExcelProperty(value = "委托方类型")
    @JsonProperty("healthid")
    private String healthid;


    private String healthidtext;

    /**
     *
     */
    @JsonProperty("vocationdayallowed")
    private Long vocationdayallowed;

    /**
     *
     */
    @JsonProperty("sickdayallowed")
    private Long sickdayallowed;

    /**
     *
     */
    @JsonProperty("fraternitydayallowed")
    private Long fraternitydayallowed;

    /**
     * QQ号码1
     */
    @ExcelProperty(value = "QQ号码1")
    @JsonProperty("interests")
    private String interests;

    /**
     * 指定单证员
     */
    @ExcelProperty(value = "指定单证员")
    @JsonProperty("strength")
    private String strength;

    /**
     *
     */
    @JsonProperty("photo")
    private String photo;

    /**
     *
     */
    @JsonProperty("vocationdayacc")
    private Long vocationdayacc;

    /**
     *
     */
    @JsonProperty("sickdayacc")
    private Long sickdayacc;

    /**
     *
     */
    @JsonProperty("fraternitydayacc")
    private Long fraternitydayacc;

    /**
     *
     */
    @JsonProperty("personaldayacc")
    private Long personaldayacc;

    /**
     * 资料齐全
     */
    @ExcelProperty(value = "资料齐全")
    @JsonProperty("absencedayacc")
    private String absencedayacc;

    /**
     * 部门
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("deptid")
    private Long deptid;

    /**
     *
     */
    @JsonProperty("groupid")
    private Long groupid;

    /**
     *
     */
    @JsonProperty("flag")
    private Long flag;

    /**
     *
     */
    @JsonProperty("kaohjc")
    private String kaohjc;

    /**
     *
     */
    @JsonProperty("caiwkhf")
    private String caiwkhf;

    /**
     *
     */
    @JsonProperty("infodate")
    private Date infodate;

    /**
     *
     */
    @JsonProperty("poinvertype")
    private Long poinvertype;

    /**
     *
     */
    @JsonProperty("state")
    private String state;

    /**
     *
     */
    @JsonProperty("city")
    private String city;

    /**
     *
     */
    @JsonProperty("taxno")
    private String taxno;

    /**
     *
     */
    @JsonProperty("conamee")
    private String conamee;

    /**
     * 动态头数据
     */
    private LinkedHashMap<String, Object> dynamicData = new LinkedHashMap<>();


}
