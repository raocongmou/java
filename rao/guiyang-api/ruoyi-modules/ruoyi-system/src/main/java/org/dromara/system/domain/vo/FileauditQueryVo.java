package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;

@Data
@ExcelIgnoreUnannotated
public class FileauditQueryVo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private String control2;          // "Y     "
    private String control1;          // "      "
    private Integer deptid;           // 197
    private Integer employeeid;       // 申请人
    private String statusflag;        // 就是审批状态
    private Date undodate;            // 申请撤销时间
    private String undomemo;          // ""
    private String objname;           // "出口结算单                    "
    private String proposerCmnt;      // ""
    private String undoflag;          // "  "
    private Long objid;               // 对应的单据id
    private Integer auditClass;       // 1 (注意JSON中是AuditClass)
    private String auditgroupno;      // "AG146               "
    private Integer tableid;          // 1
    private String contral;           // "1"
    private String objectno;          // "JS20  "  审批单据类型
    private Date lastauditdate;       // "2023-01-09 00:00:00"
    private String objno;            // "EA2947-22001        "
    private Integer employeeid1;      // 0
    private Long processid;           // 403225
    private Integer employeeid2;      // 0
    private Date objdate;             // "2023-01-04 16:42:59"
    private Date objdate2;            // "2023-01-04 16:42:59"
    private Date objdate1;            // null
    private Integer objpriority;      // 3
    private Integer applytype;        // 1
    private String empname;  //申请人名字
    private String employeename;  // 合作方名字
    private String employeeno;   //合作方编号
    private BigDecimal amount;  //金额

    //原始单据对象内容
    private Map<String, Object> objinfo;

}
