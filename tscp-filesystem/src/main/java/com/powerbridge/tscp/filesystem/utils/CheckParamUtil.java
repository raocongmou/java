package com.powerbridge.tscp.filesystem.utils;


import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import com.powerbridge.tscp.filesystem.enums.CommonResultEnum;
import com.powerbridge.tscp.filesystem.exception.BusinessException;

public class CheckParamUtil {

    Map<String, Object> map = new HashMap<>();

    public CheckParamUtil put(Object object, String parameterName) {
        map.put(parameterName, object);
        return this;
    }

    public static CheckParamUtil getInstance(){
        return new CheckParamUtil();
    }

    /**
     * 校验
     * @return DataMessage
     */
    public void checkParameter() throws BusinessException {
        for(Entry<String, Object> entry : map.entrySet()) {
          if(isEmpty(entry.getValue())){
              throw new BusinessException(CommonResultEnum.COMMON_ERROR_603,entry.getKey());
          }
        }
    }

    public String toString(Object object) {
        return object == null ? "" : object.toString();
    }

    public boolean isEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public boolean isEmpty(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    public boolean isEmpty(String string) {
        return toString(string).isEmpty();
    }

    public boolean isEmptyTrim(String string) {
        return toString(string).trim().isEmpty();
    }

    public boolean isEmpty(Object object) {
        return toString(object).isEmpty();
    }

    public boolean isEmptyTrim(Object object) {
        return toString(object).trim().isEmpty();
    }

    public <T> boolean isEmpty(T[] array) {
        return array == null || array.length == 0;
    }
}
