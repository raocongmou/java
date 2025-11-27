package org.dromara.system.tools;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.ReflectUtil;
import cn.hutool.core.util.StrUtil;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

/**
 * 通用工具类
 */
public class CommTools {

    /**
     * 去除数组内对象的字符串空格
     * @param
     * @return
     */
    public static <T>  void clearStrBlank(List<T> Arr) {

        if (Arr == null || Arr.isEmpty()) {
            return;
        }
        CollUtil.map(Arr, (obj) -> {
            LinkedHashMap<String, Object> stringObjectMap = new LinkedHashMap<>();
            if (obj instanceof HashMap) {
                stringObjectMap =(LinkedHashMap<String, Object>) BeanUtil.toBean(obj, LinkedHashMap.class);
                MapUtil.map(stringObjectMap, (key, value) -> {
                    if (value instanceof String) {
                        ((HashMap<String, Object>) obj).put(key, StrUtil.trim((String) value));

                    }

                    return value;
                });
            } else if (obj instanceof LinkedHashMap) {
                stringObjectMap =(LinkedHashMap<String, Object>) BeanUtil.toBean(obj, LinkedHashMap.class);
                MapUtil.map(stringObjectMap, (key, value) -> {
                    if (value instanceof String) {
                        ((LinkedHashMap<String, Object>) obj).put(key, StrUtil.trim((String) value));

                    }
                    return value;
                });
            } else{
                stringObjectMap = (LinkedHashMap<String, Object>) BeanUtil.beanToMap(obj);
                MapUtil.map(stringObjectMap, (key, value) -> {
                    if (value instanceof String) {
                        ReflectUtil.setFieldValue(obj, key, StrUtil.trim((String) value));

                    }

                    return value;
                });
            }



            return obj;


        },false);


    }

    /**
     * 去除对象属性中的前后空格
     * @param obj
     * @param <T>
     */
    public static <T>  T clearStrBlankone(T obj){
        LinkedHashMap<String, Object> stringObjectMap = (LinkedHashMap<String, Object>) BeanUtil.beanToMap(obj);

        MapUtil.map(stringObjectMap, (key, value) -> {


            if (value instanceof String) {
                if (obj instanceof HashMap){
                    ((HashMap<String, Object>) obj).put(key, StrUtil.trim((String) value));
                }else {
                    ReflectUtil.setFieldValue(obj, key, StrUtil.trim((String) value));
                }
            }

            return value;
        });
        return obj;

    }

}
