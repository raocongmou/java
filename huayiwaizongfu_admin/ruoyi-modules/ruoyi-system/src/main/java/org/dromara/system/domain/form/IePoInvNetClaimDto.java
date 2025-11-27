package org.dromara.system.domain.form;

import java.util.List;

public class IePoInvNetClaimDto {
    private List<Long> invPkIdList;
    private Long empId;
    private Long deptId;
    private Long employeeId;
    private String salerName;
    private String salerTaxNo;
    private String rlSalerTaxNo;
    private String vendorNo;
    private String erpInvClass;
    private String erpInvType;
    private String rlType;
    private int createPayment;

    public IePoInvNetClaimDto() {
    }

    public List<Long> getInvPkIdList() {
        return invPkIdList;
    }

    public void setInvPkIdList(List<Long> invPkIdList) {
        this.invPkIdList = invPkIdList;
    }

    public Long getDeptId() {
        return deptId == null ? 0L : deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getSalerName() {
        return salerName;
    }

    public void setSalerName(String salerName) {
        this.salerName = salerName;
    }

    public String getSalerTaxNo() {
        return salerTaxNo;
    }

    public void setSalerTaxNo(String salerTaxNo) {
        this.salerTaxNo = salerTaxNo;
    }

    public String getVendorNo() {
        return vendorNo;
    }

    public void setVendorNo(String vendorNo) {
        this.vendorNo = vendorNo;
    }

    public String getErpInvClass() {
        return erpInvClass;
    }

    public void setErpInvClass(String erpInvClass) {
        this.erpInvClass = erpInvClass;
    }

    public String getErpInvType() {
        return erpInvType;
    }

    public void setErpInvType(String erpInvType) {
        this.erpInvType = erpInvType;
    }

    public String getRlType() {
        return rlType;
    }

    public void setRlType(String rlType) {
        this.rlType = rlType;
    }

    public int getCreatePayment() {
        return createPayment;
    }

    public void setCreatePayment(int createPayment) {
        this.createPayment = createPayment;
    }

    public Long getEmpId() {
        return empId;
    }

    public void setEmpId(Long empId) {
        this.empId = empId;
    }

    public String getRlSalerTaxNo() {
        return rlSalerTaxNo;
    }

    public void setRlSalerTaxNo(String rlSalerTaxNo) {
        this.rlSalerTaxNo = rlSalerTaxNo;
    }

    @Override
    public String toString() {
        return "IePoInvNetClaimDto{" +
            "invPkIdList=" + invPkIdList +
            ", empId=" + empId +
            ", deptId=" + deptId +
            ", employeeId=" + employeeId +
            ", salerName='" + salerName + '\'' +
            ", salerTaxNo='" + salerTaxNo + '\'' +
            ", rlSalerTaxNo='" + rlSalerTaxNo + '\'' +
            ", vendorNo='" + vendorNo + '\'' +
            ", erpInvClass='" + erpInvClass + '\'' +
            ", erpInvType='" + erpInvType + '\'' +
            ", rlType='" + rlType + '\'' +
            ", createPayment=" + createPayment +
            '}';
    }
}
