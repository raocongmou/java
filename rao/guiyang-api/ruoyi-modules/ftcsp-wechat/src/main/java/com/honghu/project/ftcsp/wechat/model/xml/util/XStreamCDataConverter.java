package com.honghu.project.ftcsp.wechat.model.xml.util;

import com.thoughtworks.xstream.converters.basic.StringConverter;

/**
 * @Author: wizard
 * @Time: 2019/11/26 13:31
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */
public class XStreamCDataConverter extends StringConverter {
    public XStreamCDataConverter() {
    }

    @Override
    public String toString(Object obj) {
        return "<![CDATA[" + super.toString(obj) + "]]>";
    }

}
