package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywWarehouseInventory;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;





/**
 * 入库单库存信息视图对象 hhyw_warehouse_inventory
 *
 * @author Xsx
 * @date 2025-09-19
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywWarehouseInventory.class)
public class HhywWarehouseInventoryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 仓库
     */
    @JsonProperty("wareloc")
    @ExcelProperty("wareloc")
    private String wareloc;

    /**
     * 结余数量
     */
    @JsonProperty("jysl")
    @ExcelProperty("jysl")
    private BigDecimal jysl;
    /**
     * 结余金额
     */
    @JsonProperty("jyje")
    @ExcelProperty("jyje")
    private BigDecimal jyje;

    /**
     * 单据类型
     */
    @JsonProperty("wareHsClss")
    @ExcelProperty("wareHsClss")
    private String wareHsClss;


    /**
     * 单据号
     */
    @JsonProperty("wareHsNo")
    @ExcelProperty("wareHsNo")
    private String wareHsNo;




    /**
     * 发票号
     */
    @JsonProperty("purchaseNo")
    @ExcelProperty("purchaseNo")
    private String purchaseNo;


    /**
     * 供货商合同号
     */
    @JsonProperty("reltvcontractno")
    @ExcelProperty("reltvcontractno")
    private String reltvcontractno;


    /**
     * 供货商
     */
    @JsonProperty("vendorName")
    @ExcelProperty("vendorName")
    private String vendorName;


    /**
     * 产品号
     */
    @JsonProperty("pdtno1")
    @ExcelProperty("pdtno1")
    private String pdtno1;
    /**
     * 品名（中文）
     */
    @JsonProperty("pdtNamec")
    @ExcelProperty("pdtNamec")
    private String pdtNamec;
    /**
     * 品名（英文）
     */
    @JsonProperty("pdtnamee")
    @ExcelProperty("pdtnamee")
    private String pdtnamee;

    /**
     * 款号
     */
    @JsonProperty("ticketno")
    @ExcelProperty("ticketno")
    private String ticketno;


    /**
     * 规格
     */
    @JsonProperty("spec")
    @ExcelProperty("spec")
    private String spec;

    /**
     * 生产厂家
     */
    @JsonProperty("pmanufactory")
    @ExcelProperty("pmanufactory")
    private String pmanufactory;


    /**
     * 原产地
     */
    @JsonProperty("originalcountry")
    @ExcelProperty("originalcountry")
    private String originalcountry;


    /**
     * 单位
     */
    @JsonProperty("uom")
    @ExcelProperty("uom")
    private String uom;

    /**
     * 含税成本价
     */
    @JsonProperty("unitCost")
    @ExcelProperty("unitCost")
    private BigDecimal unitCost;
    /**
     * 不含税成本价
     */
    @JsonProperty("unitCostNT")
    @ExcelProperty("unitCostNT")
    private BigDecimal unitCostNT;
    /**
     * 入库
     */
    @JsonProperty("recQnttyPiece")
    @ExcelProperty("recQnttyPiece")
    private BigDecimal recQnttyPiece;
    /**
     * 销售出库
     */
    @JsonProperty("outFQnttyPiece1")
    @ExcelProperty("outFQnttyPiece1")
    private BigDecimal outFQnttyPiece1;


    /**
     * 销售出库未验收
     */
    @JsonProperty("outQnttyPiece1")
    @ExcelProperty("outQnttyPiece1")
    private BigDecimal outQnttyPiece1;


    /**
     * 可预定
     */
    @JsonProperty("kydsl")
    @ExcelProperty("kydsl")
    private BigDecimal kydsl;

    /**
     * 入库日期
     */
    @JsonProperty("inDate")
    @ExcelProperty("inDate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date inDate;


    /**
     * 库存天数
     */
    @JsonProperty("kcdays")
    @ExcelProperty("kcdays")
    private BigDecimal kcdays;

    /**
     * 提单号
     */
    @JsonProperty("retchar1")
    @ExcelProperty("retchar1")
    private String retchar1;




    /**
     * 部门id
     */
    @JsonProperty("deptId")
    @ExcelProperty("deptId")
    private String deptId;

    /**
     * 部门
     */
    @JsonProperty("deptname")
    @ExcelProperty("deptname")
    private String deptname;


    /**
     * 业务员
     */
    @JsonProperty("saleperson")
    @ExcelProperty("saleperson")
    private String saleperson;

    /**
     * 业务员名称
     */
    @JsonProperty("salepersonname")
    @ExcelProperty("salepersonname")
    private String salepersonname;

    /**
     * 合作协议
     */
    @JsonProperty("protocolno")
    @ExcelProperty("protocolno")
    private String protocolno;


    /**
     * 合作方id
     */
    @JsonProperty("employeeId")
    @ExcelProperty("employeeId")
    private String employeeId;

    /**
     * 合作方名称
     */
    @JsonProperty("employeename")
    @ExcelProperty("employeename")
    private String employeename;


    /**
     * 结余件数
     */
    @JsonProperty("jsjs")
    @ExcelProperty("jsjs")
    private String jsjs;


    /**
     * 入库件数
     */
    @JsonProperty("recQnttyItem")
    @ExcelProperty("recQnttyItem")
    private BigDecimal recQnttyItem;

    /**
     * 出库件数
     */
    @JsonProperty("outFQnttyItem1")
    @ExcelProperty("outFQnttyItem1")
    private BigDecimal outFQnttyItem1;


    /**
     * 识别码
     */
    @JsonProperty("ordermid")
    @ExcelProperty("ordermid")
    private String ordermid;


    /**
     * 验收日期
     */
    @JsonProperty("recieveDate")
    @ExcelProperty("recieveDate")
    private Date recieveDate;

    /**
     * 进口发票号
     */
    @JsonProperty("expNoticNo")
    @ExcelProperty("expNoticNo")
    private String expNoticNo;

    /**
     * 客户信息
     */
    @JsonProperty("custname")
    @ExcelProperty("custname")
    private String custname;


    /**
     * 制单人id
     */
    @JsonProperty("empid")
    @ExcelProperty("empid")
    private String empid;

    /**
     * 制单人名字
     */
    @JsonProperty("empname")
    @ExcelProperty("empname")
    private String empname;

    private Integer rowNo;

    private Long WareHsId;

    private String Remark;

    @TableField("ioType")
    private String ioType;
    @TableField("WareHsIdI")
    private Long WareHsIdI;

}
