package com.honghu.project.ftcsp.wechat.model.xml.util;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamConverter;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serializable;

/**
 * @Author: wizard
 * @Time: 2019/11/26 13:40
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */

@XStreamAlias("ScanCodeInfo")
public class ScanCodeInfo implements Serializable {
    private static final long serialVersionUID = 4745181270645050122L;
    @XStreamAlias("ScanType")
    @XStreamConverter(XStreamCDataConverter.class)
    private String scanType;
    @XStreamAlias("ScanResult")
    @XStreamConverter(XStreamCDataConverter.class)
    private String scanResult;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
    }

    public ScanCodeInfo() {
    }

    public String getScanType() {
        return this.scanType;
    }

    public String getScanResult() {
        return this.scanResult;
    }

    public void setScanType(String scanType) {
        this.scanType = scanType;
    }

    public void setScanResult(String scanResult) {
        this.scanResult = scanResult;
    }

}
