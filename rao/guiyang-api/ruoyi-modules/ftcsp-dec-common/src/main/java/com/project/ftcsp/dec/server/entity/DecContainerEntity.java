package com.project.ftcsp.dec.server.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;

/**
 * @Author x
 */
@TableName("dec_container")
public class DecContainerEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "uuid", type = IdType.ASSIGN_UUID)
    private String uuid;

    @TableField("entryId")
    private String entryId;

    @TableField("seqNo")
    private String seqNo;

    /**
     * 集装箱号
     */
    @TableField("containerId")
    private String containerId;

    /**
     * 集装箱规格
     */
    @TableField("containerMd")
    private String containerMd;

    /**
     * 商品项号(商品项号用半角逗号分隔，如“1,3”)
     */
    @TableField("goodsNo")
    private String goodsNo;

    /**
     * 拼箱标识 - 0-否 1-是
     */
    @TableField("lclFlag")
    private String lclFlag;

    /**
     * 箱货重量
     */
    @TableField("goodsContaWt")
    private Double goodsContaWt;

    /**
     * 自重
     */
    @TableField("containerWt")
    private Double containerWt;

    @TableField("modifyDate")
    private Date modifyDate;

    public DecContainerEntity() {
    }

    @Override
    public String toString() {
        return "DecContainerEntity{" +
                "uuid='" + uuid + '\'' +
                ", entryId='" + entryId + '\'' +
                ", seqNo='" + seqNo + '\'' +
                ", containerId='" + containerId + '\'' +
                ", containerMd='" + containerMd + '\'' +
                ", goodsNo='" + goodsNo + '\'' +
                ", lclFlag='" + lclFlag + '\'' +
                ", goodsContaWt=" + goodsContaWt +
                ", containerWt=" + containerWt +
                '}';
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public String getSeqNo() {
        return seqNo;
    }

    public void setSeqNo(String seqNo) {
        this.seqNo = seqNo;
    }

    public String getContainerId() {
        return containerId;
    }

    public void setContainerId(String containerId) {
        this.containerId = containerId;
    }

    public String getContainerMd() {
        return containerMd;
    }

    public void setContainerMd(String containerMd) {
        this.containerMd = containerMd;
    }

    public String getGoodsNo() {
        return goodsNo;
    }

    public void setGoodsNo(String goodsNo) {
        this.goodsNo = goodsNo;
    }

    public String getLclFlag() {
        return lclFlag;
    }

    public void setLclFlag(String lclFlag) {
        this.lclFlag = lclFlag;
    }

    public Double getGoodsContaWt() {
        return goodsContaWt;
    }

    public void setGoodsContaWt(Double goodsContaWt) {
        this.goodsContaWt = goodsContaWt;
    }

    public Double getContainerWt() {
        return containerWt;
    }

    public void setContainerWt(Double containerWt) {
        this.containerWt = containerWt;
    }

    public Date getModifyDate() {
        return modifyDate;
    }

    public void setModifyDate(Date modifyDate) {
        this.modifyDate = modifyDate;
    }
}
