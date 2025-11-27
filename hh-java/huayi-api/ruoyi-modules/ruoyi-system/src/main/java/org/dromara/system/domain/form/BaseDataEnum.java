package org.dromara.system.domain.form;

public class BaseDataEnum {
    private String code;
    private String name;
    private String remark;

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

    public BaseDataEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public BaseDataEnum(String code, String name, String remark) {
        this.code = code;
        this.name = name;
        this.remark = remark;
    }

    public BaseDataEnum() {
    }

    @Override
    public String toString() {
        return "BaseDataEnum{" +
            "code='" + code + '\'' +
            ", name='" + name + '\'' +
            '}';
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
