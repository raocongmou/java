package com.powerbridge.tscp.filesystem.utils;

import org.apache.tomcat.util.codec.binary.Base64;

import java.io.UnsupportedEncodingException;

/**
 * @Author: wizard
 * @Time: 2019/10/15 9:33
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */
public class StringUtil {

    public static String changeStatus(String str) {
        if (str == null || "".equals(str.trim())) {
            return str;
        }
        if ("Y".equals(str.trim().toUpperCase())) {
            return "是";
        }
        if ("N".equals(str.trim().toUpperCase())) {
            return "否";
        }
        return str;
    }


    public static String base64(String data) {
        try {
            return Base64.encodeBase64String(data.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return null;
    }


    public static String byteToString(String data) throws UnsupportedEncodingException {
        return new String(Base64.decodeBase64(data));
    }
}
