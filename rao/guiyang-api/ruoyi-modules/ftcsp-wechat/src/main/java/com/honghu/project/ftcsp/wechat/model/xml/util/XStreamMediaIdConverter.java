package com.honghu.project.ftcsp.wechat.model.xml.util;

/**
 * @Author: wizard
 * @Time: 2019/11/26 13:55
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */
public class XStreamMediaIdConverter extends XStreamCDataConverter {
    public XStreamMediaIdConverter() {
    }

    @Override
    public String toString(Object obj) {
        return "<MediaId>" + super.toString(obj) + "</MediaId>";
    }
}

