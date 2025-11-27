package com.project.ftcsp.dec.server.util;

import com.alibaba.fastjson.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 11:55
 * @Description: TODO
 * @Version 1.0
 ***/
public class JsonUtil {

    private final static Logger log = LoggerFactory.getLogger(JsonUtil.class);

    public static  <T> T getJsonObject(String fileContent, Class<T> clazz) {
        try {
            return JSONObject.parseObject(fileContent, clazz);
        } catch (Exception e) {
            log.error("json解析失败。对象={},内容-{}", clazz.getName(), fileContent);
        }
        return null;
    }
}
