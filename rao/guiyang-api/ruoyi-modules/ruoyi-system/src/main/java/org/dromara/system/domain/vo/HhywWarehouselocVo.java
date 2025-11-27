package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywWarehouseloc;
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
 * 仓库主视图对象 hhyw_warehouseloc
 *
 * @author Xsx
 * @date 2025-09-02
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywWarehouseloc.class)
public class HhywWarehouselocVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 仓库编码
     */
    @ExcelProperty(value = "仓库编码")
    @JsonProperty("warelocno")
    private String warelocno;

    /**
     * 仓库简称
     */
    @ExcelProperty(value = "仓库简称")
    @JsonProperty("wareloc")
    private String wareloc;

    /**
     * 数据类型
     */
    @ExcelProperty(value = "数据类型")
    @JsonProperty("type")
    private String type;

    /**
     * 仓库名称
     */
    @ExcelProperty(value = "仓库名称")
    @JsonProperty("warename")
    private String warename;

    /**
     * 仓库地址
     */
    @ExcelProperty(value = "仓库地址")
    @JsonProperty("addr")
    private String addr;

    /**
     * 注册资本
     */
    @ExcelProperty(value = "注册资本")
    @JsonProperty("regcapital")
    private BigDecimal regcapital;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态")
    @JsonProperty("state")
    private String state;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 库存上限
     */
    @ExcelProperty(value = "库存上限")
    @JsonProperty("totalvalue")
    private BigDecimal totalvalue;

    /**
     * 打印名称
     */
    @ExcelProperty(value = "打印名称")
    @JsonProperty("printname")
    private String printname;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("custno")
    private String custno;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("custname")
    private String custname;

    /**
     * 仓库组
     */
    @ExcelProperty(value = "仓库组")
    @JsonProperty("warelocgroup")
    private String warelocgroup;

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
     * 联系人
     */
    @ExcelProperty(value = "联系人")
    @JsonProperty("contact")
    private String contact;

    /**
     * 仓库类型
     */
    @ExcelProperty(value = "仓库类型")
    @JsonProperty("waretype")
    private String waretype;

    /**
     * 地区
     */
    @ExcelProperty(value = "地区")
    @JsonProperty("area")
    private String area;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("flag2")
    private Long flag2;

    /**
     * 系统日期
     */
    @ExcelProperty(value = "系统日期")
    @JsonProperty("sysdate")
    private Date sysdate;


}
