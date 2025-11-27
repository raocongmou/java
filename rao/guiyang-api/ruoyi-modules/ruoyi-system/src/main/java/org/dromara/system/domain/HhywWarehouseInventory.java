package org.dromara.system.domain;

import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;

/**
 * 入库单库存信息对象 hhyw_warehouse_inventory
 *
 * @author Xsx
 * @date 2025-09-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
//@TableName("hhyw_warehouse_inventory")
public class HhywWarehouseInventory extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    private String wareloc;

    private String reltvcontractno;

    private String wareHsClss;

    private String purchaseNo;

    private String vendorName;

    private String pdtno1;

    private String pdtNamec;

    private String pdtnamee;

    private String ticketno;

    private String spec;

    private String pmanufactory;

    private String originalcountry;

    private String uom;

    private BigDecimal unitCost;

    private BigDecimal unitCostNT;

    private BigDecimal recQnttyPiece;

    private BigDecimal outFQnttyPiece1;

    private BigDecimal outQnttyPiece1;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date inDate;

    private BigDecimal recQnttyItem;

    private BigDecimal outFQnttyItem1;

    private String ordermid;

    private String deptId;

    private String deptname;

    private String saleperson;

    private String salepersonname;

    private String employeename;

    private String retchar1;

    private String protocolno;

    private String jsjs;

    private BigDecimal kydsl;

    private Long wareHsNo;





}
