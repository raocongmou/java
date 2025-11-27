package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigDecimal;
import java.util.Date;

@DS("sqlserverdb")
@TableName("ie_poinvoicem_hx")
public class IePoInvNetHx {
    @TableId(type = IdType.AUTO)
    @TableField("hxId")
    private Long hxId;
    @TableField("poInvCode")
    private String poInvCode;
    @TableField("poInvNo")
    private String poInvNo;
    @TableField("poInvm_pkid")
    private Long poInvm_pkid;
    @TableField("hxObjectNo")
    private String hxObjectNo;
    @TableField("warehsId")
    private Long warehsId;
    @TableField("warehsMid")
    private Long warehsMid;
    @TableField("warehsno")
    private String warehsno;
    @TableField("entryId")
    private String entryId;
    @TableField("gno")
    private String gno;
    @TableField("invId")
    private Long invId;
    @TableField("invoiceNo")
    private String invoiceNo;
    @TableField("pdtName")
    private String pdtName;
    @TableField("spec")
    private String spec;
    @TableField("pdtCode")
    private String pdtCode;
    @TableField("pdtId")
    private Long pdtId;
    @TableField("hsCode")
    private String hsCode;
    @TableField("unit")
    private String unit;
    @TableField("qty")
    private BigDecimal qty;
    @TableField("unitPrice")
    private BigDecimal unitPrice;
    @TableField("detailAmount")
    private BigDecimal detailAmount;
    @TableField("taxRate")
    private BigDecimal taxRate;
    @TableField("dTra")
    private BigDecimal dTra;
    @TableField("taxAmount")
    private BigDecimal taxAmount;
    @TableField("vendorNo")
    private String vendorNo;
    @TableField("vendorName")
    private String vendorName;
    @TableField("orgCoNo")
    private String orgCoNo;
    @TableField("orgNo")
    private String orgNo;
    @TableField("employeeNo")
    private String employeeNo;
    @TableField("empNo")
    private String empNo;
    @TableField("rz_flag")
    private String rz_flag;
    @TableField("rz_time")
    private Date rz_time;
    @TableField("rz_user")
    private String rz_user;
    @TableField("makeTime")
    private Date makeTime;
    @TableField("detailNo")
    private int detailNo;
    @TableField("pdtName_jx")
    private String pdtName_jx;
    @TableField("pdtName_dj")
    private String pdtName_dj;
    @TableField("poInvType")
    private String poInvType;
    @TableField("taxCode")
    private String taxCode;
    @TableField("taxFlag")
    private Integer taxFlag;
    @TableField("dtra_1")
    private BigDecimal dtra_1;
    @TableField("qty_ck")
    private BigDecimal qty_ck;
    @TableField("unit_ck")
    private String unit_ck;
    @TableField("qty_jx")
    private BigDecimal qty_jx;
    @TableField("unit_jx")
    private String unit_jx;
    @TableField("rltype_flag")
    private Integer rltype_flag;
    @TableField("dtra_taxcode")
    private String dtra_taxcode;
    @TableField("uuid")
    private String uuid;

    @TableField(exist = false)
    private Date exportDate;

    public IePoInvNetHx() {

    }

    @Override
    public String toString() {
        return "IePoInvNetHx{" +
            "hxId=" + hxId +
            ", poInvCode='" + poInvCode + '\'' +
            ", poInvNo='" + poInvNo + '\'' +
            ", poInvm_pkid=" + poInvm_pkid +
            ", hxObjectNo='" + hxObjectNo + '\'' +
            ", warehsId=" + warehsId +
            ", warehsMid=" + warehsMid +
            ", warehsno='" + warehsno + '\'' +
            ", entryId='" + entryId + '\'' +
            ", gno='" + gno + '\'' +
            ", invId=" + invId +
            ", invoiceNo='" + invoiceNo + '\'' +
            ", pdtName='" + pdtName + '\'' +
            ", spec='" + spec + '\'' +
            ", pdtCode='" + pdtCode + '\'' +
            ", pdtId=" + pdtId +
            ", hsCode='" + hsCode + '\'' +
            ", unit='" + unit + '\'' +
            ", qty=" + qty +
            ", unitPrice=" + unitPrice +
            ", detailAmount=" + detailAmount +
            ", taxRate=" + taxRate +
            ", dTra=" + dTra +
            ", taxAmount=" + taxAmount +
            ", vendorNo='" + vendorNo + '\'' +
            ", vendorName='" + vendorName + '\'' +
            ", orgCoNo='" + orgCoNo + '\'' +
            ", orgNo='" + orgNo + '\'' +
            ", employeeNo='" + employeeNo + '\'' +
            ", empNo='" + empNo + '\'' +
            ", rz_flag='" + rz_flag + '\'' +
            ", rz_time=" + rz_time +
            ", rz_user='" + rz_user + '\'' +
            ", makeTime=" + makeTime +
            ", detailNo=" + detailNo +
            ", pdtName_jx='" + pdtName_jx + '\'' +
            ", pdtName_dj='" + pdtName_dj + '\'' +
            ", poInvType='" + poInvType + '\'' +
            ", taxCode='" + taxCode + '\'' +
            ", taxFlag=" + taxFlag +
            ", dtra_1=" + dtra_1 +
            ", qty_ck=" + qty_ck +
            ", unit_ck='" + unit_ck + '\'' +
            ", qty_jx=" + qty_jx +
            ", unit_jx='" + unit_jx + '\'' +
            ", rltype_flag=" + rltype_flag +
            ", dtra_taxcode='" + dtra_taxcode + '\'' +
            ", uuid='" + uuid + '\'' +
            '}';
    }

    public Long getHxId() {
        return hxId;
    }

    public void setHxId(Long hxId) {
        this.hxId = hxId;
    }

    public String getPoInvCode() {
        return poInvCode;
    }

    public void setPoInvCode(String poInvCode) {
        this.poInvCode = poInvCode;
    }

    public String getPoInvNo() {
        return poInvNo;
    }

    public void setPoInvNo(String poInvNo) {
        this.poInvNo = poInvNo;
    }

    public Long getPoInvm_pkid() {
        return poInvm_pkid;
    }

    public void setPoInvm_pkid(Long poInvm_pkid) {
        this.poInvm_pkid = poInvm_pkid;
    }

    public String getHxObjectNo() {
        return hxObjectNo;
    }

    public void setHxObjectNo(String hxObjectNo) {
        this.hxObjectNo = hxObjectNo;
    }

    public Long getWarehsId() {
        return warehsId;
    }

    public void setWarehsId(Long warehsId) {
        this.warehsId = warehsId;
    }

    public Long getWarehsMid() {
        return warehsMid;
    }

    public void setWarehsMid(Long warehsMid) {
        this.warehsMid = warehsMid;
    }

    public String getWarehsno() {
        return warehsno;
    }

    public void setWarehsno(String warehsno) {
        this.warehsno = warehsno;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public String getGno() {
        return gno;
    }

    public void setGno(String gno) {
        this.gno = gno;
    }

    public Long getInvId() {
        return invId;
    }

    public void setInvId(Long invId) {
        this.invId = invId;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public String getPdtName() {
        return pdtName;
    }

    public void setPdtName(String pdtName) {
        this.pdtName = pdtName;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getPdtCode() {
        return pdtCode;
    }

    public void setPdtCode(String pdtCode) {
        this.pdtCode = pdtCode;
    }

    public Long getPdtId() {
        return pdtId;
    }

    public void setPdtId(Long pdtId) {
        this.pdtId = pdtId;
    }

    public String getHsCode() {
        return hsCode;
    }

    public void setHsCode(String hsCode) {
        this.hsCode = hsCode;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getQty() {
        return qty;
    }

    public void setQty(BigDecimal qty) {
        this.qty = qty;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getDetailAmount() {
        return detailAmount;
    }

    public void setDetailAmount(BigDecimal detailAmount) {
        this.detailAmount = detailAmount;
    }

    public BigDecimal getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(BigDecimal taxRate) {
        this.taxRate = taxRate;
    }

    public BigDecimal getdTra() {
        return dTra;
    }

    public void setdTra(BigDecimal dTra) {
        this.dTra = dTra;
    }

    public BigDecimal getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }

    public String getVendorNo() {
        return vendorNo;
    }

    public void setVendorNo(String vendorNo) {
        this.vendorNo = vendorNo;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public String getOrgCoNo() {
        return orgCoNo;
    }

    public void setOrgCoNo(String orgCoNo) {
        this.orgCoNo = orgCoNo;
    }

    public String getOrgNo() {
        return orgNo;
    }

    public void setOrgNo(String orgNo) {
        this.orgNo = orgNo;
    }

    public String getEmployeeNo() {
        return employeeNo;
    }

    public void setEmployeeNo(String employeeNo) {
        this.employeeNo = employeeNo;
    }

    public String getEmpNo() {
        return empNo;
    }

    public void setEmpNo(String empNo) {
        this.empNo = empNo;
    }

    public String getRz_flag() {
        return rz_flag;
    }

    public void setRz_flag(String rz_flag) {
        this.rz_flag = rz_flag;
    }

    public Date getRz_time() {
        return rz_time;
    }

    public void setRz_time(Date rz_time) {
        this.rz_time = rz_time;
    }

    public String getRz_user() {
        return rz_user;
    }

    public void setRz_user(String rz_user) {
        this.rz_user = rz_user;
    }

    public Date getMakeTime() {
        return makeTime;
    }

    public void setMakeTime(Date makeTime) {
        this.makeTime = makeTime;
    }

    public int getDetailNo() {
        return detailNo;
    }

    public void setDetailNo(int detailNo) {
        this.detailNo = detailNo;
    }

    public String getPdtName_jx() {
        return pdtName_jx;
    }

    public void setPdtName_jx(String pdtName_jx) {
        this.pdtName_jx = pdtName_jx;
    }

    public String getPdtName_dj() {
        return pdtName_dj;
    }

    public void setPdtName_dj(String pdtName_dj) {
        this.pdtName_dj = pdtName_dj;
    }

    public String getPoInvType() {
        return poInvType;
    }

    public void setPoInvType(String poInvType) {
        this.poInvType = poInvType;
    }

    public String getTaxCode() {
        return taxCode;
    }

    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
    }

    public Integer getTaxFlag() {
        return taxFlag;
    }

    public void setTaxFlag(Integer taxFlag) {
        this.taxFlag = taxFlag;
    }

    public BigDecimal getDtra_1() {
        return dtra_1;
    }

    public void setDtra_1(BigDecimal dtra_1) {
        this.dtra_1 = dtra_1;
    }

    public BigDecimal getQty_ck() {
        return qty_ck;
    }

    public void setQty_ck(BigDecimal qty_ck) {
        this.qty_ck = qty_ck;
    }

    public String getUnit_ck() {
        return unit_ck;
    }

    public void setUnit_ck(String unit_ck) {
        this.unit_ck = unit_ck;
    }

    public BigDecimal getQty_jx() {
        return qty_jx;
    }

    public void setQty_jx(BigDecimal qty_jx) {
        this.qty_jx = qty_jx;
    }

    public String getUnit_jx() {
        return unit_jx;
    }

    public void setUnit_jx(String unit_jx) {
        this.unit_jx = unit_jx;
    }

    public Integer getRltype_flag() {
        return rltype_flag;
    }

    public void setRltype_flag(Integer rltype_flag) {
        this.rltype_flag = rltype_flag;
    }

    public String getDtra_taxcode() {
        return dtra_taxcode;
    }

    public void setDtra_taxcode(String dtra_taxcode) {
        this.dtra_taxcode = dtra_taxcode;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public Date getExportDate() {
        return exportDate;
    }

    public void setExportDate(Date exportDate) {
        this.exportDate = exportDate;
    }
}
