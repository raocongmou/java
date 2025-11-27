package org.dromara.system.domain.condition;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Objects;

public class IePoInvNetCondition extends PageQuery {
    private Long userId;
    private String userNo;

    //是否认领    0 未认领  1 已认领
    private Integer sfrl;
    //认领人
    private Integer empId;
    // 认领时间返回  可以放在 params 里面  前端不用的单独处理
    private String beginRlDate;
    private String endRlDate;
    //认领部门
    private Integer deptId;
    // 合作方
    private Integer employeeId;
    // 发票号
    private String poInvoiceNo;
    // 发票类型  后面会有枚举类型给出。 key即是 poInvoiceType
    private String poInvoiceType;
    //  发票日期   可以放在 params 里面  前端不用的单独处理
    private String beginPoInvoiceDate;
    private String endPoInvoiceDate;
    //公司简称
    private String coNameJc;
    // 认证状态 会有 枚举类型给出， 而且列表上面的rz_flag 字段 需要转换
    private String rzFlag;
    // 销方名称
    private String salerName;
    /// 税号
    private String salerTaxNo;
    // 下拉选择    费用/货款，自行处理
    private String erpInvClass;

    private JSONObject params;

    private String dataShareStr;
    private String sqlInitStr;

    public boolean querySql() {
        if (!StringUtils.isEmpty(poInvoiceNo)
            || !StringUtils.isEmpty(poInvoiceType)
            || !StringUtils.isEmpty(coNameJc)
            || !StringUtils.isEmpty(rzFlag)
            || !StringUtils.isEmpty(salerName)
            || !StringUtils.isEmpty(salerTaxNo)
            || !StringUtils.isEmpty(erpInvClass)) {
            return true;
        }
        if (getDeptId() > 0 || getEmployeeId() > 0 || getEmpId() > 0) {
            return true;
        }

        if (Objects.nonNull(sfrl)) {
            return true;
        }

        JSONArray auditstatuArr = params.getJSONArray("auditStatus");
        if (Objects.nonNull(auditstatuArr) && auditstatuArr.size() > 0) {
            return true;
        }

        String beginRlDate = params.getString("beginRlDate");
        String endRlDate = params.getString("endRlDate");
        String beginPoInvoiceDate = params.getString("beginPoInvoiceDate");
        String endPoInvoiceDate = params.getString("endPoInvoiceDate");

        if (!StringUtils.isAllEmpty(beginRlDate, endRlDate, beginPoInvoiceDate, endPoInvoiceDate)) {
            return true;
        }


        return false;
    }

    public void convertParam() {

        this.beginRlDate = params.getString("beginRlDate");
        this.endRlDate = params.getString("endRlDate");
        this.beginPoInvoiceDate = params.getString("beginPoInvoiceDate");
        this.endPoInvoiceDate = params.getString("endPoInvoiceDate");
    }

    public IePoInvNetCondition() {
    }

    @Override
    public String toString() {
        return "IePoInvNetCondition{" +
            "userId=" + userId +
            ", userNo='" + userNo + '\'' +
            ", sfrl=" + sfrl +
            ", empId=" + empId +
            ", beginRlDate='" + beginRlDate + '\'' +
            ", endRlDate='" + endRlDate + '\'' +
            ", deptId=" + deptId +
            ", employeeId=" + employeeId +
            ", poInvoiceNo='" + poInvoiceNo + '\'' +
            ", poInvoiceType='" + poInvoiceType + '\'' +
            ", beginPoInvoiceDate='" + beginPoInvoiceDate + '\'' +
            ", endPoInvoiceDate='" + endPoInvoiceDate + '\'' +
            ", coNameJc='" + coNameJc + '\'' +
            ", rzFlag='" + rzFlag + '\'' +
            ", salerName='" + salerName + '\'' +
            ", salerTaxNo='" + salerTaxNo + '\'' +
            ", erpInvClass='" + erpInvClass + '\'' +
            ", params=" + params +
            ", dataShareStr='" + dataShareStr + '\'' +
            ", sqlInitStr='" + sqlInitStr + '\'' +
            '}';
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo;
    }

    public Integer getSfrl() {
        return sfrl;
    }

    public void setSfrl(Integer sfrl) {
        this.sfrl = sfrl;
    }

    public Integer getEmpId() {
        return empId == null ? 0 : empId;
    }

    public void setEmpId(Integer empId) {
        this.empId = empId;
    }

    public String getBeginRlDate() {
        return beginRlDate;
    }

    public void setBeginRlDate(String beginRlDate) {
        this.beginRlDate = beginRlDate;
    }

    public String getEndRlDate() {
        return endRlDate;
    }

    public void setEndRlDate(String endRlDate) {
        this.endRlDate = endRlDate;
    }

    public Integer getDeptId() {
        return deptId == null ? 0 : deptId;
    }

    public void setDeptId(Integer deptId) {
        this.deptId = deptId;
    }

    public Integer getEmployeeId() {
        return employeeId == null ? 0 : employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public String getPoInvoiceNo() {
        return poInvoiceNo;
    }

    public void setPoInvoiceNo(String poInvoiceNo) {
        this.poInvoiceNo = poInvoiceNo;
    }

    public String getPoInvoiceType() {
        return poInvoiceType;
    }

    public void setPoInvoiceType(String poInvoiceType) {
        this.poInvoiceType = poInvoiceType;
    }

    public String getBeginPoInvoiceDate() {
        return beginPoInvoiceDate;
    }

    public void setBeginPoInvoiceDate(String beginPoInvoiceDate) {
        this.beginPoInvoiceDate = beginPoInvoiceDate;
    }

    public String getEndPoInvoiceDate() {
        return endPoInvoiceDate;
    }

    public void setEndPoInvoiceDate(String endPoInvoiceDate) {
        this.endPoInvoiceDate = endPoInvoiceDate;
    }

    public String getCoNameJc() {
        return coNameJc;
    }

    public void setCoNameJc(String coNameJc) {
        this.coNameJc = coNameJc;
    }

    public String getRzFlag() {
        return rzFlag;
    }

    public void setRzFlag(String rzFlag) {
        this.rzFlag = rzFlag;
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

    public String getErpInvClass() {
        return erpInvClass;
    }

    public void setErpInvClass(String erpInvClass) {
        this.erpInvClass = erpInvClass;
    }

    public String getDataShareStr() {
        return dataShareStr;
    }

    public void setDataShareStr(String dataShareStr) {
        this.dataShareStr = dataShareStr;
    }

    public JSONObject getParams() {
        return params;
    }

    public void setParams(JSONObject params) {
        this.params = params;
    }

    public String getSqlInitStr() {
        return sqlInitStr;
    }

    public void setSqlInitStr(String sqlInitStr) {
        this.sqlInitStr = sqlInitStr;
    }
}
