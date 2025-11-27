
package org.dromara.system.domain.proc;

import java.math.BigDecimal;
import java.util.Date;

public class HscodeDtraEntity {
    private Long pkid;
    private Long cnt;
    private String code;
    private String name;
    private String dwcode;
    private String unit;
    private String sz;
    private BigDecimal atr;
    private BigDecimal atr1;
    private BigDecimal dtra;
    private BigDecimal dtra1;
    private BigDecimal clde;
    private BigDecimal cjdl;
    private Date st_date;
    private Date end_date;

    public HscodeDtraEntity() {
    }

    @Override
    public String toString() {
        return "HscodeDtraEntity{" +
            "pkid=" + pkid +
            ", cnt=" + cnt +
            ", code='" + code + '\'' +
            ", name='" + name + '\'' +
            ", dwcode='" + dwcode + '\'' +
            ", unit='" + unit + '\'' +
            ", sz='" + sz + '\'' +
            ", atr=" + atr +
            ", atr1=" + atr1 +
            ", dtra=" + dtra +
            ", dtra1=" + dtra1 +
            ", clde=" + clde +
            ", cjdl=" + cjdl +
            ", st_date=" + st_date +
            ", end_date=" + end_date +
            '}';
    }

    public Long getPkid() {
        return pkid;
    }

    public void setPkid(Long pkid) {
        this.pkid = pkid;
    }

    public Long getCnt() {
        return cnt;
    }

    public void setCnt(Long cnt) {
        this.cnt = cnt;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDwcode() {
        return dwcode;
    }

    public void setDwcode(String dwcode) {
        this.dwcode = dwcode;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getSz() {
        return sz;
    }

    public void setSz(String sz) {
        this.sz = sz;
    }

    public BigDecimal getAtr() {
        return atr;
    }

    public void setAtr(BigDecimal atr) {
        this.atr = atr;
    }

    public BigDecimal getAtr1() {
        return atr1;
    }

    public void setAtr1(BigDecimal atr1) {
        this.atr1 = atr1;
    }

    public BigDecimal getDtra() {
        return dtra;
    }

    public void setDtra(BigDecimal dtra) {
        this.dtra = dtra;
    }

    public BigDecimal getDtra1() {
        return dtra1;
    }

    public void setDtra1(BigDecimal dtra1) {
        this.dtra1 = dtra1;
    }

    public BigDecimal getClde() {
        return clde;
    }

    public void setClde(BigDecimal clde) {
        this.clde = clde;
    }

    public BigDecimal getCjdl() {
        return cjdl;
    }

    public void setCjdl(BigDecimal cjdl) {
        this.cjdl = cjdl;
    }

    public Date getSt_date() {
        return st_date;
    }

    public void setSt_date(Date st_date) {
        this.st_date = st_date;
    }

    public Date getEnd_date() {
        return end_date;
    }

    public void setEnd_date(Date end_date) {
        this.end_date = end_date;
    }
}
