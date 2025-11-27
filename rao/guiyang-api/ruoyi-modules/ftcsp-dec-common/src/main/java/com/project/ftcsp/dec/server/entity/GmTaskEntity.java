package com.project.ftcsp.dec.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.util.Date;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/22 10:40
 * @Description: TODO
 * @Version 1.0
 ***/
@TableName("dec_auto_put_seqNo")
public class GmTaskEntity {
    @TableId
    private Long pkId;
    private String selTradeCode;
    private String cusCiqNo;
    private Integer putStatus;
    private Date putDate;

    @Override
    public String toString() {
        return "GmTaskEntity{" +
                "pkId=" + pkId +
                ", selTradeCode='" + selTradeCode + '\'' +
                ", cusCiqNo='" + cusCiqNo + '\'' +
                ", putStatus=" + putStatus +
                ", putDate=" + putDate +
                '}';
    }

    public GmTaskEntity() {
    }

    public String getCusCiqNo() {
        return cusCiqNo;
    }

    public void setCusCiqNo(String cusCiqNo) {
        this.cusCiqNo = cusCiqNo;
    }

    public String getSelTradeCode() {
        return selTradeCode;
    }

    public void setSelTradeCode(String selTradeCode) {
        this.selTradeCode = selTradeCode;
    }

    public Long getPkId() {
        return pkId;
    }

    public void setPkId(Long pkId) {
        this.pkId = pkId;
    }

    public Integer getPutStatus() {
        return putStatus;
    }

    public void setPutStatus(Integer putStatus) {
        this.putStatus = putStatus;
    }

    public Date getPutDate() {
        return putDate;
    }

    public void setPutDate(Date putDate) {
        this.putDate = putDate;
    }
}
