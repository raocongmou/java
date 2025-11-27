package org.dromara.system.domain.form;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.IeDocFiles;
import org.dromara.system.domain.IePaymentm;
import org.dromara.system.domain.IePayments;
import org.dromara.system.domain.bo.IeFilesuploadBo;

import java.util.ArrayList;
import java.util.List;

public class ErpIePaymentFo extends IePayments {
    private String employeeName;
    private String deptName;
    private String empId1Name;
    private String teamName;
    private String personName;

    private List<IePaymentm> items = new ArrayList<IePaymentm>();
    private List<IeDocFiles> fileItems = new ArrayList<>();
    private PayItemObject payment = new PayItemObject();
    private PayFileObject file = new PayFileObject();

    private JSONObject fileftp = new JSONObject();



    public String getPersonName() {
        return personName;
    }

    public void setPersonName(String personName) {
        this.personName = personName;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getEmpId1Name() {
        return empId1Name;
    }

    public void setEmpId1Name(String empId1Name) {
        this.empId1Name = empId1Name;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public ErpIePaymentFo() {

    }

    @Override
    public String toString() {
        return "ErpIePaymentFo{" +
            "items=" + items +
            ", fileItems=" + fileItems +
            ", payment=" + payment +
            ", file=" + file +
            '}';
    }

    public List<IePaymentm> getItems() {
        return items;
    }

    public void setItems(List<IePaymentm> items) {
        this.items = items;
    }

    public List<IeDocFiles> getFileItems() {
        return fileItems;
    }

    public void setFileItems(List<IeDocFiles> fileItems) {
        this.fileItems = fileItems;
    }

    public PayItemObject getPayment() {
        return payment;
    }

    public void setPayment(PayItemObject payment) {
        this.payment = payment;
    }

    public PayFileObject getFile() {
        return file;
    }

    public void setFile(PayFileObject file) {
        this.file = file;
    }

    public JSONObject getFileftp() {
        return fileftp;
    }

    public void setFileftp(JSONObject fileftp) {
        this.fileftp = fileftp;
    }

    public static class PayFileObject {
        private List<IeDocFiles> insertRecords;
        private List<IeDocFiles> updateRecords;
        private List<IeDocFiles> removeRecords;

        public List<IeDocFiles> getInsertRecords() {
            return insertRecords;
        }

        public void setInsertRecords(List<IeDocFiles> insertRecords) {
            this.insertRecords = insertRecords;
        }

        public List<IeDocFiles> getUpdateRecords() {
            return updateRecords;
        }

        public void setUpdateRecords(List<IeDocFiles> updateRecords) {
            this.updateRecords = updateRecords;
        }

        public List<IeDocFiles> getRemoveRecords() {
            return removeRecords;
        }

        public void setRemoveRecords(List<IeDocFiles> removeRecords) {
            this.removeRecords = removeRecords;
        }

        @Override
        public String toString() {
            return "PayFileObject{" +
                "insertRecords=" + insertRecords +
                ", updateRecords=" + updateRecords +
                ", removeRecords=" + removeRecords +
                '}';
        }

        public PayFileObject() {
        }

    }

    public static class PayItemObject {
        private List<IePaymentm> insertRecords;
        private List<IePaymentm> updateRecords;
        private List<IePaymentm> removeRecords;
        private List<IePaymentm> allRecords;

        public List<IePaymentm> getInsertRecords() {
            return insertRecords;
        }

        public void setInsertRecords(List<IePaymentm> insertRecords) {
            this.insertRecords = insertRecords;
        }

        public List<IePaymentm> getUpdateRecords() {
            return updateRecords;
        }

        public void setUpdateRecords(List<IePaymentm> updateRecords) {
            this.updateRecords = updateRecords;
        }

        public List<IePaymentm> getRemoveRecords() {
            return removeRecords;
        }

        public void setRemoveRecords(List<IePaymentm> removeRecords) {
            this.removeRecords = removeRecords;
        }

        public List<IePaymentm> getAllRecords() {
            return allRecords;
        }

        public void setAllRecords(List<IePaymentm> allRecords) {
            this.allRecords = allRecords;
        }

        @Override
        public String toString() {
            return "PayItemObject{" +
                "insertRecords=" + insertRecords +
                ", updateRecords=" + updateRecords +
                ", removeRecords=" + removeRecords +
                '}';
        }

        public PayItemObject() {
        }
    }
}
