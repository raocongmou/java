package com.honghu.project.ftcsp.wechat.model.result;

public class QrCodeResult {
    private String ticket;
    private String url;
    private int expire_seconds;

    public QrCodeResult() {
    }

    @Override
    public String toString() {
        return "QrCodeResult{" +
            "ticket='" + ticket + '\'' +
            ", url='" + url + '\'' +
            ", expire_seconds=" + expire_seconds +
            '}';
    }

    public String getTicket() {
        return ticket;
    }

    public void setTicket(String ticket) {
        this.ticket = ticket;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public int getExpire_seconds() {
        return expire_seconds;
    }

    public void setExpire_seconds(int expire_seconds) {
        this.expire_seconds = expire_seconds;
    }
}
