package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.util.Date;

/**
 * 单证单据打印对象 ie_invoice_attach1
 *
 * @author Xsx
 * @date 2025-01-08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_invoice_attach1")
public class IeInvoiceAttach1 extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "attchid",type = IdType.AUTO)
    private Long attchid;

    /**
     * 出口单证号
     */
    @TableField("invoiceno")
    private String invoiceno;

    /**
     * 单据类型
     */
    @TableField("objectno")
    private String objectno;

    /**
     * 份数
     */
    @TableField("refdocno")
    private String refdocno;

    /**
     * 制单日期
     */
    @TableField("docdate")
    private Date docdate;

    /**
     * 附加内容
     */
    @TableField("ObjText")
    private String ObjText;

    /**
     * 题头
     */
    @TableField("TitleName")
    private String TitleName;

    @TableField("uniqueid")
    private Integer uniqueid;

    @TableField(exist = false)
    private String ObjNameC;


}
