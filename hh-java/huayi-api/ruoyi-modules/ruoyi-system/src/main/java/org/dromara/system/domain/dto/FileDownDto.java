package org.dromara.system.domain.dto;

public class FileDownDto {
    private String objectNo;
    private String objNo;
    private Long objId;
    private Long refFilePkId;
    private Long userId;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getObjectNo() {
        return objectNo;
    }

    public void setObjectNo(String objectNo) {
        this.objectNo = objectNo;
    }

    public String getObjNo() {
        return objNo;
    }

    public void setObjNo(String objNo) {
        this.objNo = objNo;
    }

    public Long getObjId() {
        return objId;
    }

    public void setObjId(Long objId) {
        this.objId = objId;
    }

    public Long getRefFilePkId() {
        return refFilePkId;
    }

    public void setRefFilePkId(Long refFilePkId) {
        this.refFilePkId = refFilePkId;
    }

    public FileDownDto() {
    }

    @Override
    public String toString() {
        return "FileDownDto{" +
            "objectNo='" + objectNo + '\'' +
            ", objNo='" + objNo + '\'' +
            ", objId=" + objId +
            ", refFilePkId=" + refFilePkId +
            '}';
    }
}
