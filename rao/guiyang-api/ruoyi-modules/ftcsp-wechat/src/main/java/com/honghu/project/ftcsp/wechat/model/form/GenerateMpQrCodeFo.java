package com.honghu.project.ftcsp.wechat.model.form;

public class GenerateMpQrCodeFo {
    private String page;
    private String scene;
    private Boolean check_path;
    private String env_version;


    public GenerateMpQrCodeFo() {
    }

    @Override
    public String toString() {
        return "GenerateMpQrCodeFo{" +
            "page='" + page + '\'' +
            ", scene='" + scene + '\'' +
            ", check_path=" + check_path +
            ", env_version='" + env_version + '\'' +
            '}';
    }

    public String getPage() {
        return page;
    }

    public void setPage(String page) {
        this.page = page;
    }

    public String getScene() {
        return scene;
    }

    public void setScene(String scene) {
        this.scene = scene;
    }

    public Boolean getCheck_path() {
        return check_path;
    }

    public void setCheck_path(Boolean check_path) {
        this.check_path = check_path;
    }

    public String getEnv_version() {
        return env_version;
    }

    public void setEnv_version(String env_version) {
        this.env_version = env_version;
    }
}
