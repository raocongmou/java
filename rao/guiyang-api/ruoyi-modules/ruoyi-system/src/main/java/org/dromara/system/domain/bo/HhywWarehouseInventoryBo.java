package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywWarehouseInventory;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import java.io.Serial;

/**
 * 入库单库存信息业务对象 hhyw_warehouse_inventory
 *
 * @author Xsx
 * @date 2025-09-19
 */
@Data
@AutoMapper(target = HhywWarehouseInventory.class, reverseConvertGenerate = false)
public class HhywWarehouseInventoryBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 仓库名称
     */
//    @NotBlank(message = "仓库名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String WareLoc;

    /**
     * 验收数量结余
     */
//    @NotNull(message = "验收数量结余不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long jysl;

    /**
     * 金额结余
     */
//    @NotNull(message = "金额结余不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long jyje;

    /**
     * 单据类型
     */
//    @NotBlank(message = "单据类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String WareHsClss;

    /**
     * 入库单号
     */
//    @NotNull(message = "入库单号不能为空", groups = { EditGroup.class })
    private Long WareHsNo;

    /**
     * 进口发票号
     */
//    @NotBlank(message = "进口发票号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PurchaseNo;

    /**
     * 外商合同号
     */
//    @NotBlank(message = "外商合同号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String relvContractno;

    /**
     * 供应商名称
     */
//    @NotBlank(message = "供应商名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String VendorName;

    /**
     * 商品号
     */
//    @NotBlank(message = "商品号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdno1;

    /**
     * 商品中文品名
     */
//    @NotBlank(message = "商品中文品名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PdtNamec;

    /**
     * 商品英文品名
     */
//    @NotBlank(message = "商品英文品名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtnamee;

    /**
     * 商品款号
     */
//    @NotBlank(message = "商品款号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ticketno;

    /**
     * 商品规格
     */
//    @NotBlank(message = "商品规格不能为空", groups = { AddGroup.class, EditGroup.class })
    private String spec;

    /**
     * 生产厂家
     */
//    @NotBlank(message = "生产厂家不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pmanufactory;

    /**
     * 原产地
     */
//    @NotBlank(message = "原产地不能为空", groups = { AddGroup.class, EditGroup.class })
    private String originalcountry;

    /**
     * 采购单位
     */
//    @NotBlank(message = "采购单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String UOM;

    /**
     * 含税成本价
     */
//    @NotNull(message = "含税成本价不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long UnitCost;

    /**
     * 无税成本价
     */
//    @NotNull(message = "无税成本价不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long UnitCostNT;

    /**
     * 实入数量
     */
//    @NotNull(message = "实入数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long RecQnttyPiece;

    /**
     * 已验收实出数量
     */
//    @NotNull(message = "已验收实出数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long OutQnttyPiece1;

    /**
     * 未验收应出数量
     */
//    @NotNull(message = "未验收应出数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long outqnttypiece1Unchecked;

    /**
     * 可动用数量
     */
//    @NotNull(message = "可动用数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long kydsl;

    /**
     * 入库日期
     */
//    @NotNull(message = "入库日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date InDate;

    /**
     * 库存天数
     */
//    @NotNull(message = "库存天数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long kcdays;

    /**
     * 进口到单信息
     */
//    @NotBlank(message = "进口到单信息不能为空", groups = { AddGroup.class, EditGroup.class })
    private String retchar1;

    /**
     * 部门ID
     */
//    @NotNull(message = "部门ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long DeptId;

    /**
     * 业务员
     */
//    @NotNull(message = "业务员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long saleperson;

    /**
     * 合作协议号
     */
//    @NotBlank(message = "合作协议号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String protocolno;

    /**
     * 合作方
     */
//    @NotNull(message = "合作方不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmployeeId;
    private Long empid;



    /**
     * 件数结余
     */
//    @NotNull(message = "件数结余不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long jsjs;

    /**
     * 实入件数
     */
//    @NotNull(message = "实入件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long RecQnttyItem;

    /**
     * 实出件数
     */
//    @NotNull(message = "实出件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long OutQnttyItem1;

    /**
     * 识别码
     */
//    @NotNull(message = "识别码不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ordermid;

    private Long Warehsid;

    private Long warehmid;



    private Integer stockStatus;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date endrecieveDate;

}
