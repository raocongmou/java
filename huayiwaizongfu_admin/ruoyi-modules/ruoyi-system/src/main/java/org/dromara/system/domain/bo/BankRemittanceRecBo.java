package org.dromara.system.domain.bo;

import org.dromara.system.domain.BankRemittanceRec;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 【请填写功能名称】业务对象 bank_remittance_rec
 *
 * @author Xsx
 * @date 2025-02-06
 */
@Data
@AutoMapper(target = BankRemittanceRec.class, reverseConvertGenerate = false)
public class BankRemittanceRecBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ORISEQ;

    /**
     * 本方单位
     */
    @NotBlank(message = "本方单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ACTNAM;

    /**
     * 本方账号
     */
    @NotBlank(message = "本方账号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ACTNBR;

    /**
     * 银行流水号
     */
    @NotBlank(message = "银行流水号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String BNKFLW;

    /**
     * 交易日期
     */
    @NotNull(message = "交易日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date BNKTIM;

    /**
     * 对方账号
     */
    @NotBlank(message = "对方账号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String OTHACT;

    /**
     * 对方单位
     */
    @NotBlank(message = "对方单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String OTHNAM;

    /**
     * 对方开户行
     */
    @NotBlank(message = "对方开户行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String OTHOPN;

    /**
     * 收汇金额
     */
    @NotNull(message = "收汇金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TRSBAL;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer ITMDIR;

    /**
     * 用途
     */
    @NotBlank(message = "用途不能为空", groups = { AddGroup.class, EditGroup.class })
    private String NUSAGE;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String BNKTYP;

    /**
     * 币种
     */
    @NotBlank(message = "币种不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CCYNBR;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CLTSEQ;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CURSEQ;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String DTLSEQ;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PAYCTG;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PTCTYP;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String TRSCOD;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date UPDTIM;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String VCDSTS;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date VLTDAT;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String WHRFRM;

    /**
     * 单据类型
     */
    @NotBlank(message = "单据类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String doctype;

    /**
     * 收汇水单号
     */
    @NotBlank(message = "收汇水单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String setno;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long setid;

    /**
     * 公司简称
     */
    @NotBlank(message = "公司简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno;


    /****  以下是搜索字段  *****/

    /**
     * 收汇金额开始
     */
    private Double beginTRSBAL;
    /**
     * 收汇金额结束
     */
    private Double endToTRSBAL;


}
