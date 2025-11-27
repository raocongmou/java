package org.dromara.system.domain.excelvo;

import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 委托方 （合作方）导出对象
 */
@Data
@ExcelIgnoreUnannotated
public class WeiTuoFangExcelVo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;


//    编号	姓名	余额	利润余额	电话	移动电话	传真	电子邮件	地址地址	委托方类型	单位名称	身份证号码	部门	团队	指定单证员	指定结算员	冻结
    @ExcelProperty(value = "编号", index = 0)
    private String employeeno;

    @ExcelProperty(value = "合作方", index = 1)
    private String employeename;


    @ExcelProperty(value = "余额", index = 2)
    private Double c_zye;

    @ExcelProperty(value = "利润余额", index = 3)
    private Double c_lrye;


    @ExcelProperty(value = "电话", index = 4)
    private String telephone;
    @ExcelProperty(value = "移动电话", index = 5)
    private String mobile;
    @ExcelProperty(value = "传真", index = 6)
    private String fax;

    @ExcelProperty(value = "电子邮件", index = 7)
    private String email;
    @ExcelProperty(value = "地址", index = 8)
    private String address;

    /**
     * 10 个人  20 企业  30 工厂
     */
    @ExcelProperty(value = "合作方类型", index = 9)
    private String hezuotype;

    @ExcelProperty(value = "单位名称", index = 10)
    private String coname;

    @ExcelProperty(value = "身份证号码", index = 11)
    private String idcard;


    @ExcelProperty(value = "部门名称", index = 12)
    private String deptname;


    @ExcelProperty(value = "团队名称", index = 13)
    private String dept_team;


    @ExcelProperty(value = "指定单证员", index = 14)
    private String inv_employeename;

    @ExcelProperty(value = "指定结算员", index = 15)
    private String settle_employeename;

    @ExcelProperty(value = "冻结", index = 16, converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp="0=未冻结,1=冻结", separator=",")
    private String emp_flag;




}
