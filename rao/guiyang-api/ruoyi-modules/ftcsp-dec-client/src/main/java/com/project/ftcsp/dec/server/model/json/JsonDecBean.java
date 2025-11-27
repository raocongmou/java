package com.project.ftcsp.dec.server.model.json;

import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 14:31
 * @Description: TODO
 * @Version 1.0
 ***/
public class JsonDecBean {
    private JsonDecHeadBean head;
    private List<JsonDecListBean> list;
    private JsonDecStateBean state;
    private List<JsonDecContainerBean> container;
    private List<JsonDecCertificateBean> certificate;
    private Boolean old;
    private List<JsonDecDocBean> decDoc;
    private List<JsonDecStatusBean> status;

    public JsonDecBean() {
    }

    @Override
    public String toString() {
        return "JsonDecBean{" +
                "head=" + head +
                ", list=" + list +
                ", state=" + state +
                ", container=" + container +
                ", certificate=" + certificate +
                ", old=" + old +
                ", decDoc=" + decDoc +
                ", status=" + status +
                '}';
    }

    public JsonDecHeadBean getHead() {
        return head;
    }

    public void setHead(JsonDecHeadBean head) {
        this.head = head;
    }

    public List<JsonDecListBean> getList() {
        return list;
    }

    public void setList(List<JsonDecListBean> list) {
        this.list = list;
    }

    public JsonDecStateBean getState() {
        return state;
    }

    public void setState(JsonDecStateBean state) {
        this.state = state;
    }

    public List<JsonDecContainerBean> getContainer() {
        return container;
    }

    public void setContainer(List<JsonDecContainerBean> container) {
        this.container = container;
    }

    public List<JsonDecCertificateBean> getCertificate() {
        return certificate;
    }

    public void setCertificate(List<JsonDecCertificateBean> certificate) {
        this.certificate = certificate;
    }

    public Boolean getOld() {
        return old;
    }

    public void setOld(Boolean old) {
        this.old = old;
    }

    public List<JsonDecDocBean> getDecDoc() {
        return decDoc;
    }

    public void setDecDoc(List<JsonDecDocBean> decDoc) {
        this.decDoc = decDoc;
    }

    public List<JsonDecStatusBean> getStatus() {
        return status;
    }

    public void setStatus(List<JsonDecStatusBean> status) {
        this.status = status;
    }
}
