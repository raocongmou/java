package com.project.ftcsp.dec.server.model.json;

/**
 * @Author`
 * @email
 * @Date 2021-05-08 10:46
 * @remark
 **/

public class JsonDecStateBean {
    private String status;

    public JsonDecStateBean() {
    }

    @Override
    public String toString() {
        return "JsonDecStateBean{" +
                "status='" + status + '\'' +
                '}';
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
