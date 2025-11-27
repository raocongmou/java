package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

@Data
@DS("sqlserverdb")
public class spFileaudit implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;


    private String action;
    private Integer processid;
    private Integer objid;
    private String objno;
    private String objectno;
    private String objname;
    private Integer objpriority;
    private Integer employeeid;
    private Integer deptid;
    private Date objdate;
    private Date lastauditdate;
    private String proposercmnt;
    private Integer employeeid1;
    private String auditgroupno;
    private Date objdate1;
    private String statusflag;
    private String undoflag;
    private Date undodate;
    private String control1;
    private String control2;
    private String contral;
    private Integer auditclass;
    private Integer employeeid2;
    private Integer applytype;
    private Date objdate2;
    private Integer auditmode;
    private Integer auditman;
    private String auditstatus;
    //点击了哪个按钮
    private String witchbtn;

}
