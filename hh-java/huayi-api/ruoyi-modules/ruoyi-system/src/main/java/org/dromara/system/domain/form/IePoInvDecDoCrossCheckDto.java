package org.dromara.system.domain.form;

import org.dromara.common.core.utils.StringUtils;

import java.math.BigDecimal;
import java.util.List;

public class IePoInvDecDoCrossCheckDto {
    private Long userId;
    //    private List<Long> mPkIdList;
    private List<CrossInvDot> invDtos;
    private List<CrossDecDot> decDtos;

    public List<CrossInvDot> getInvDtos() {
        return invDtos;
    }

    public void setInvDtos(List<CrossInvDot> invDtos) {
        this.invDtos = invDtos;
    }

    public List<CrossDecDot> getDecDtos() {
        return decDtos;
    }

    public void setDecDtos(List<CrossDecDot> decDtos) {
        this.decDtos = decDtos;
    }


    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "IePoInvDecDoCrossCheckDto{" +
            "invDtos=" + invDtos +
            ", decDtos=" + decDtos +
            '}';
    }

    public IePoInvDecDoCrossCheckDto() {
    }


    public static class CrossDecDot {
        private String invoiceNo;
        private Long invoiceMid;
        private BigDecimal hxQty;


        public CrossDecDot() {
        }

        @Override
        public String toString() {
            return "CrossDecDot{" +
                "invoiceNo='" + invoiceNo + '\'' +
                ", invoiceMid=" + invoiceMid +
                ", hxQty=" + hxQty +
                '}';
        }

        public String getInvoiceNo() {
            return StringUtils.trimToEmpty(invoiceNo);
        }

        public void setInvoiceNo(String invoiceNo) {
            this.invoiceNo = invoiceNo;
        }

        public Long getInvoiceMid() {
            return invoiceMid;
        }

        public void setInvoiceMid(Long invoiceMid) {
            this.invoiceMid = invoiceMid;
        }

        public BigDecimal getHxQty() {
            return hxQty;
        }

        public void setHxQty(BigDecimal hxQty) {
            this.hxQty = hxQty;
        }
    }

    public static class CrossInvDot {
        private String poInvoiceCode;
        private String poInvoiceNo;
        private Long mPkId;

        public CrossInvDot() {
        }

        @Override
        public String toString() {
            return "CrossInvDot{" +
                "poInvoiceCode='" + poInvoiceCode + '\'' +
                ", poInvoiceNo='" + poInvoiceNo + '\'' +
                ", mPkId=" + mPkId +
                '}';
        }

        public String getPoInvoiceCode() {
            return poInvoiceCode;
        }

        public void setPoInvoiceCode(String poInvoiceCode) {
            this.poInvoiceCode = poInvoiceCode;
        }

        public String getPoInvoiceNo() {
            return poInvoiceNo;
        }

        public void setPoInvoiceNo(String poInvoiceNo) {
            this.poInvoiceNo = poInvoiceNo;
        }

        public Long getmPkId() {
            return mPkId;
        }

        public void setmPkId(Long mPkId) {
            this.mPkId = mPkId;
        }
    }
}
