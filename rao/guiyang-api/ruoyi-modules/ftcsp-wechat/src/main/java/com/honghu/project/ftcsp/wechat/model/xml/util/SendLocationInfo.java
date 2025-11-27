package com.honghu.project.ftcsp.wechat.model.xml.util;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamConverter;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serializable;

/**
 * @Author: wizard
 * @Time: 2019/11/26 13:42
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */

@XStreamAlias("SendLocationInfo")
public class SendLocationInfo implements Serializable {
    private static final long serialVersionUID = 6633214140499161130L;
    @XStreamAlias("Location_X")
    @XStreamConverter(XStreamCDataConverter.class)
    private String locationX;
    @XStreamAlias("Location_Y")
    @XStreamConverter(XStreamCDataConverter.class)
    private String locationY;
    @XStreamAlias("Scale")
    @XStreamConverter(XStreamCDataConverter.class)
    private String scale;
    @XStreamAlias("Label")
    @XStreamConverter(XStreamCDataConverter.class)
    private String label;
    @XStreamAlias("Poiname")
    @XStreamConverter(XStreamCDataConverter.class)
    private String poiName;

    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
    }

    public SendLocationInfo() {
    }

    public String getLocationX() {
        return this.locationX;
    }

    public String getLocationY() {
        return this.locationY;
    }

    public String getScale() {
        return this.scale;
    }

    public String getLabel() {
        return this.label;
    }

    public String getPoiName() {
        return this.poiName;
    }

    public void setLocationX(String locationX) {
        this.locationX = locationX;
    }

    public void setLocationY(String locationY) {
        this.locationY = locationY;
    }

    public void setScale(String scale) {
        this.scale = scale;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setPoiName(String poiName) {
        this.poiName = poiName;
    }


}
