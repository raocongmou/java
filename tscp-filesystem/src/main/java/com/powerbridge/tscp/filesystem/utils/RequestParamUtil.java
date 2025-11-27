package com.powerbridge.tscp.filesystem.utils;

import com.powerbridge.tscp.filesystem.exception.BussinessException;
import com.alibaba.fastjson.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @Author: wizard
 * @Time: 2019/9/10 18:57
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */

public class RequestParamUtil {
    private static Logger log = LoggerFactory.getLogger(RequestParamUtil.class);

    /**
     * @param map 参数map
     * @param key key值
     * @return
     * @throws BussinessException
     */
    public static Integer getIntegerParam(Map map, String key) throws BussinessException {
        Object obj = map.get(key);
        try {
            if (obj == null) {
                log.info("参数信息--{}", map.toString());
                log.info("获取参数{}失败", key);
                throw new BussinessException("获取参数" + key + "失败，请检查");
            }
            return Integer.valueOf(obj.toString());
        } catch (Exception e) {
            e.printStackTrace();
            throw new BussinessException("获取参数" + key + "失败，请检查");
        }
    }

    /**
     * 获取参数map 中的key
     *
     * @param map 参数map
     * @param key key值
     * @return
     * @throws BussinessException
     */
    public static String getStringParam(Map map, String key) throws BussinessException {
        try {
            Object obj = map.get(key);
            if (obj == null) {
                throw new BussinessException("获取参数" + key + "失败，请检查");
            }
            return obj.toString().trim();
        } catch (Exception e) {
            throw new BussinessException("获取参数" + key + "失败，请检查");
        }
    }
    /**
     * 获取参数map 中的key
     *
     * @param map 参数map
     * @return
     * @throws BussinessException
     */
    public static String getAccountSetParam(Map<String, Object> map) throws BussinessException {
        String accountSetCode = null;
        try {
            accountSetCode = map.get("accountSetCode").toString();
            log.info("解析之后的account set={}", accountSetCode);
        } catch (Exception e) {
            log.info("参数map={}", map.toString());
            throw new BussinessException("数据源不对，请检查!");
        }

        if ("".equals(accountSetCode)) {
            return accountSetCode;
        }
//        if (DataSourceType.DataBaseType.NDDF.toString().equals(accountSetCode)
//                || DataSourceType.DataBaseType.NDGM.toString().equals(accountSetCode)
//                || DataSourceType.DataBaseType.NDJCK.toString().equals(accountSetCode)
//                || DataSourceType.DataBaseType.NDNF.toString().equals(accountSetCode)
//                || DataSourceType.DataBaseType.NF.toString().equals(accountSetCode)) {
            return accountSetCode;
//        } else {
//            log.info("数据源错误帐套为不在枚举类型中，请检查!");
//            throw new BussinessException("帐套为不在枚举类型中，请检查!");
//        }

    }
//    public static boolean checkAccountSetParam(String accountSetCode) throws BussinessException {
//
//
//        if (DataSourceType.DataBaseType.NDDF.toString().equals(accountSetCode)
//                || DataSourceType.DataBaseType.NDGM.toString().equals(accountSetCode)
//                || DataSourceType.DataBaseType.NDJCK.toString().equals(accountSetCode)
//                || DataSourceType.DataBaseType.NDNF.toString().equals(accountSetCode)
//                || DataSourceType.DataBaseType.NF.toString().equals(accountSetCode)) {
//            return true;
//        } else {
//            log.info("数据源错误帐套为不在枚举类型中，请检查!");
//            throw new BussinessException("帐套为不在枚举类型中，请检查!");
//        }
//
//    }
    /**
     * @param map 从map中解析出所有的数据源
     * @return
     * @throws BussinessException
     */
    public static List<String> getDataSourceList(Map<String, Object> map)
            throws BussinessException {
//        Object obj = map.get("erpID");
//        if (obj == null) {
//            log.info("数据源错误erpID为null，请检查!");
//            throw new BussinessException("参数出错,请检查!--001");
//        }
//        String erpID = null;
//        if (erpID == null || erpID.trim().equals("")) {
//            log.info("数据源错误erpID为null，请检查!");
//            throw new BussinessException("参数出错,请检查!--002");
//        }
        String erpID = null;
        try {
            erpID = StringUtil.byteToString(map.get("erpID").toString());
            log.info("解析之后的erpID={}", erpID);
        } catch (Exception e) {
            log.info("参数map={}", map.toString());
            throw new BussinessException("数据源不对，请检查!");
        }

        List<String> erpIDList = new ArrayList<>();
        String[] erp = erpID.split(",");
//        for (int i = 0; i < erp.length; i++) {
//            String erpData = erp[i].toUpperCase().trim();
//            if (DataSourceType.DataBaseType.NDDF.toString().equals(erpData)
//                    || DataSourceType.DataBaseType.NDGM.toString().equals(erpData)
//                    || DataSourceType.DataBaseType.NDJCK.toString().equals(erpData)
//                    || DataSourceType.DataBaseType.NDNF.toString().equals(erpData)
//                    || DataSourceType.DataBaseType.NF.toString().equals(erpData)) {
//                erpIDList.add(erpData);
//            } else {
//                log.info("数据源错误erpID为不在枚举类型中，请检查!");
//                throw new BussinessException("参数出错,请检查! --003");
//            }
//        }
        return erpIDList;
    }

    public static Map<String, Object> getDataMap(String data) throws BussinessException {
        try {
            Map<String, Object> map = JSONObject.parseObject(data, Map.class);
            log.info("解析json={}", map.toString());
            return map;
        } catch (Exception e) {
            log.info(data);
            log.info("解析json出错，请检查!");
            throw new BussinessException("参数出错,请检查!");
        }
    }

}
