package org.dromara.system.domain.condition;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.List;
import java.util.Objects;

public class IePaymentCondition extends PageQuery {
    private Integer userId;
    private String userNo;
    private String payNo;
    private String dataShareStr;
    private String sqlInitStr;
    private String docNo;
    private JSONObject params;
    private Long employeeId;
    private Long personId;
    private Long deptId;
    private Long deptId1;
    private Long accMen1;
    private String payMode;
    private List<String> auditStatus;
    private String wtfClass;
    private String currencyCode;
    private String beginDuePayDate;
    private String endDuePayDate;
    private String beginAccPayDate;
    private String endAccPayDate;

    private String beginPayDate11;
    private String endPayDate11;

    private String beginPayDate21;
    private String endPayDate21;


    private String rcvCoName;
    private String coNameJc;
    private String remark;
    private String webNo;
    private Integer webFlag;
    private String payItem;
    private String payType;
    private String payStatus;
    private String acctCode;
    private String invoiceNo;
    private Integer invoiceFlag;

    private Integer flag1;
    private Integer flag2;
    private Integer objectNo;
    private Integer jsFlag;
    private Integer paymentType;

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    //租户
    private String tenantId;

    public IePaymentCondition() {
    }

    @Override
    public String toString() {
        return "IePaymentCondition{" +
            "userNo='" + userNo + '\'' +
            ", payNo='" + payNo + '\'' +
            '}';
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo;
    }

    public String getPayNo() {
        return payNo;
    }

    public void setPayNo(String payNo) {
        this.payNo = payNo;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getDataShareStr() {
        return dataShareStr;
    }

    public void setDataShareStr(String dataShareStr) {
        this.dataShareStr = dataShareStr;
    }

    public String getSqlInitStr() {
        return sqlInitStr;
    }

    public void setSqlInitStr(String sqlInitStr) {
        this.sqlInitStr = sqlInitStr;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public List<String> getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(List<String> auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getWtfClass() {
        return wtfClass;
    }

    public void setWtfClass(String wtfClass) {
        this.wtfClass = wtfClass;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getBeginDuePayDate() {
        return beginDuePayDate;
    }

    public void setBeginDuePayDate(String beginDuePayDate) {
        this.beginDuePayDate = beginDuePayDate;
    }

    public String getEndDuePayDate() {
        return endDuePayDate;
    }

    public void setEndDuePayDate(String endDuePayDate) {
        this.endDuePayDate = endDuePayDate;
    }

    public String getBeginAccPayDate() {
        return beginAccPayDate;
    }

    public void setBeginAccPayDate(String beginAccPayDate) {
        this.beginAccPayDate = beginAccPayDate;
    }

    public String getEndAccPayDate() {
        return endAccPayDate;
    }

    public void setEndAccPayDate(String endAccPayDate) {
        this.endAccPayDate = endAccPayDate;
    }


    public String getDocNo() {
        return docNo;
    }

    public void setDocNo(String docNo) {
        this.docNo = docNo;
    }


    public String getRcvCoName() {
        return rcvCoName;
    }

    public void setRcvCoName(String rcvCoName) {
        this.rcvCoName = rcvCoName;
    }

    public String getCoNameJc() {
        return coNameJc;
    }

    public void setCoNameJc(String coNameJc) {
        this.coNameJc = coNameJc;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getWebNo() {
        return webNo;
    }

    public void setWebNo(String webNo) {
        this.webNo = webNo;
    }

    public String getBeginPayDate11() {
        return beginPayDate11;
    }

    public void setBeginPayDate11(String beginPayDate11) {
        this.beginPayDate11 = beginPayDate11;
    }

    public String getEndPayDate11() {
        return endPayDate11;
    }

    public void setEndPayDate11(String endPayDate11) {
        this.endPayDate11 = endPayDate11;
    }

    public String getBeginPayDate21() {
        return beginPayDate21;
    }

    public void setBeginPayDate21(String beginPayDate21) {
        this.beginPayDate21 = beginPayDate21;
    }

    public String getEndPayDate21() {
        return endPayDate21;
    }

    public void setEndPayDate21(String endPayDate21) {
        this.endPayDate21 = endPayDate21;
    }

    public Long getPersonId() {
        return personId;
    }

    public void setPersonId(Long personId) {
        this.personId = personId;
    }

    public Long getAccMen1() {
        return accMen1;
    }

    public void setAccMen1(Long accMen1) {
        this.accMen1 = accMen1;
    }

    public String getPayItem() {
        return payItem;
    }

    public void setPayItem(String payItem) {
        this.payItem = payItem;
    }

    public Integer getWebFlag() {
        return webFlag;
    }

    public void setWebFlag(Integer webFlag) {
        this.webFlag = webFlag;
    }

    public String getPayStatus() {
        return payStatus;
    }

    public void setPayStatus(String payStatus) {
        this.payStatus = payStatus;
    }

    public String getAcctCode() {
        return acctCode;
    }

    public void setAcctCode(String acctCode) {
        this.acctCode = acctCode;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public Integer getInvoiceFlag() {
        return invoiceFlag;
    }

    public void setInvoiceFlag(Integer invoiceFlag) {
        this.invoiceFlag = invoiceFlag;
    }

    public Long getDeptId1() {
        return deptId1;
    }

    public void setDeptId1(Long deptId1) {
        this.deptId1 = deptId1;
    }


    public Integer getFlag1() {
        return flag1;
    }

    public void setFlag1(Integer flag1) {
        this.flag1 = flag1;
    }

    public Integer getFlag2() {
        return flag2;
    }

    public void setFlag2(Integer flag2) {
        this.flag2 = flag2;
    }

    public Integer getObjectNo() {
        return objectNo;
    }

    public void setObjectNo(Integer objectNo) {
        this.objectNo = objectNo;
    }

    public String getPayMode() {
        return payMode;
    }

    public void setPayMode(String payMode) {
        this.payMode = payMode;
    }

    public Integer getJsFlag() {
        return jsFlag;
    }

    public void setJsFlag(Integer jsFlag) {
        this.jsFlag = jsFlag;
    }

    public String getPayType() {
        return payType;
    }

    public void setPayType(String payType) {
        this.payType = payType;
    }

    public Integer getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(Integer paymentType) {
        this.paymentType = paymentType;
    }

    public boolean QuerySql() {
        if (!StringUtils.isEmpty(payNo)) {
            return true;
        }
        if (Objects.nonNull(employeeId) && employeeId > 0) {
            return true;
        }
        if (Objects.nonNull(personId) && personId > 0) {
            return true;
        }
        if (Objects.nonNull(deptId) && deptId > 0) {
            return true;
        }
        if (Objects.nonNull(deptId1) && deptId1 > 0) {
            return true;
        }
        if (Objects.nonNull(accMen1) && accMen1 > 0) {
            return true;
        }

        if (Objects.nonNull(webFlag)) {
            return true;
        }

        if (Objects.nonNull(flag1)) {
            return true;
        }

        if (Objects.nonNull(flag2)) {
            return true;
        }
        if (Objects.nonNull(objectNo)) {
            return true;
        }

        if (Objects.nonNull(jsFlag)) {
            return true;
        }

        if (Objects.nonNull(invoiceFlag)) {
            return true;
        }

        if (StringUtils.isNotEmpty(invoiceNo)) {
            return true;
        }

        if (StringUtils.isNotEmpty(payMode)) {
            return true;
        }


        if (StringUtils.isNotEmpty(wtfClass)) {
            return true;
        }
        if (StringUtils.isNotEmpty(docNo)) {
            return true;
        }
        if (StringUtils.isNotEmpty(payStatus)) {
            return true;
        }

        if (StringUtils.isNotEmpty(currencyCode)) {
            return true;
        }
        if (StringUtils.isNotEmpty(rcvCoName)) {
            return true;
        }
        if (StringUtils.isNotEmpty(coNameJc)) {
            return true;
        }
        if (StringUtils.isNotEmpty(remark)) {
            return true;
        }
        if (StringUtils.isNotEmpty(webNo)) {
            return true;
        }

        if (StringUtils.isNotEmpty(payItem)) {
            return true;
        }

        if (StringUtils.isNotEmpty(payType)) {
            return true;
        }

        if (StringUtils.isNotEmpty(acctCode)) {
            return true;
        }


        JSONArray auditstatuArr = params.getJSONArray("auditStatus");
        if (Objects.nonNull(auditstatuArr) && auditstatuArr.size() > 0) {
            return true;
        }

        String beginDuePayDate = params.getString("beginDuePayDate");
        String endDuePayDate = params.getString("endDuePayDate");
        String beginAccPayDate = params.getString("beginAccPayDate");
        String endAccPayDate = params.getString("endAccPayDate");

        String beginPayDate11 = params.getString("beginPayDate11");
        String endPayDate11 = params.getString("endPayDate11");
        String beginPayDate21 = params.getString("beginPayDate21");
        String endPayDate21 = params.getString("endPayDate21");


        if (!StringUtils.isAllEmpty(beginDuePayDate, endDuePayDate, beginAccPayDate, endAccPayDate,
            beginPayDate11, endPayDate11, beginPayDate21, endPayDate21)) {
            return true;
        }


        return false;
    }

    public JSONObject getParams() {
        return params;
    }

    public void setParams(JSONObject params) {
        this.params = params;
    }

    public void convertParam() {
        JSONArray auditstatuArr = params.getJSONArray("auditStatus");

        if (Objects.nonNull(auditstatuArr) && auditstatuArr.size() > 0) {
            this.auditStatus = JSONArray.parseArray(auditstatuArr.toJSONString(), String.class);
        }
        String beginDuePayDate = params.getString("beginDuePayDate");
        this.beginDuePayDate = beginDuePayDate;
        String endDuePayDate = params.getString("endDuePayDate");
        this.endDuePayDate = endDuePayDate;

        String beginAccPayDate = params.getString("beginAccPayDate");
        this.beginAccPayDate = beginAccPayDate;
        String endAccPayDate = params.getString("endAccPayDate");
        this.endAccPayDate = endAccPayDate;

        String beginPayDate11 = params.getString("beginPayDate11");
        this.beginPayDate11 = beginPayDate11;
        String endPayDate11 = params.getString("endPayDate11");
        this.endPayDate11 = endPayDate11;
        String beginPayDate21 = params.getString("beginPayDate21");
        this.beginPayDate21 = beginPayDate21;
        String endPayDate21 = params.getString("endPayDate21");
        this.endPayDate21 = endPayDate21;


    }
}
