package org.dromara.system.domain.form;

import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

public class ErpIePoInvBaseVo {

    private List<PoInvCodeNo> items;

    public ErpIePoInvBaseVo() {
        this.items = new ArrayList<>();
    }

    public List<PoInvCodeNo> getItems() {
        return items;
    }

    public void setItems(List<PoInvCodeNo> items) {
        this.items = items;
    }

    @Override
    public String toString() {
        return "ErpIePoInvBaseVo{" +
            "items=" + items +
            '}';
    }

    public void addItem(String poInvoiceCode, String poInvoiceNo) {
        if (CollectionUtils.isEmpty(items)) {
            items.add(new PoInvCodeNo(poInvoiceCode, poInvoiceNo));
        }
        for (int i = 0; i < items.size(); i++) {
            String itemCode = items.get(i).getPoInvoiceCode();
            String itemNo = items.get(i).getPoInvoiceNo();
            if (poInvoiceCode.equals(itemCode) && poInvoiceNo.equals(itemNo)) {
                //如果存在就不新增
                return;
            }
        }
        items.add(new PoInvCodeNo(poInvoiceCode, poInvoiceNo));
    }


    public static class PoInvCodeNo {
        private String poInvoiceCode;
        private String poInvoiceNo;

        public PoInvCodeNo() {
        }

        public PoInvCodeNo(String poInvoiceCode, String poInvoiceNo) {
            this.poInvoiceCode = poInvoiceCode;
            this.poInvoiceNo = poInvoiceNo;
        }

        @Override
        public String toString() {
            return "PoInvCodeNo{" +
                "poInvoiceCode='" + poInvoiceCode + '\'' +
                ", poInvoiceNo='" + poInvoiceNo + '\'' +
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
    }


}
