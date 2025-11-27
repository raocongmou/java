package com.honghu.project.ftcsp.wechat.model.xml.util;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamConverter;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @Author: wizard
 * @Time: 2019/11/26 13:41
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */

@XStreamAlias("SendPicsInfo")
public class SendPicsInfo implements Serializable {
    private static final long serialVersionUID = -4572837013294199227L;
    @XStreamAlias("PicList")
    protected final List<Item> picList = new ArrayList();
    @XStreamAlias("Count")
    private Long count;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
    }

    public SendPicsInfo() {
    }

    public List<Item> getPicList() {
        return this.picList;
    }

    public Long getCount() {
        return this.count;
    }

    public void setCount(Long count) {
        this.count = count;
    }


    @XStreamAlias("item")
    public static class Item implements Serializable {
        private static final long serialVersionUID = 7706235740094081194L;
        @XStreamAlias("PicMd5Sum")
        @XStreamConverter(XStreamCDataConverter.class)
        private String picMd5Sum;

        public String toString() {
            return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
        }

        public Item() {
        }

        public String getPicMd5Sum() {
            return this.picMd5Sum;
        }

        public void setPicMd5Sum(String picMd5Sum) {
            this.picMd5Sum = picMd5Sum;
        }

    }
}
