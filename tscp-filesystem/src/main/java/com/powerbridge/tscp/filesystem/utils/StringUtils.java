package com.powerbridge.tscp.filesystem.utils;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

import com.google.common.collect.Lists;

import net.sf.json.JSONObject;


/**
 * 字符串工具类 继承org.apache.commons.lang3.StringUtils类
 */
public class StringUtils extends org.apache.commons.lang3.StringUtils{

    /**
     * 首字母转大写
     * @author jamie
     * @param str
     * @return
     */
    public static String upperFirst(String str){
        if(StringUtils.isBlank(str)) {
            return "";
        } else {
            return str.substring(0,1).toUpperCase() + str.substring(1);
        }
    }

    /**
     * 封装JDK自带的UUID, 中间无-分割.
     * @author jamie
     * @return
     */
    public static String UUID(){
        return UUID.randomUUID().toString().replaceAll("-", "");
    }


    /**
     * 转换为Double类型
     */
    public static Double toDouble(Object val){
        if (val == null){
            return 0D;
        }
        try {
            return Double.valueOf(val.toString().trim());
        } catch (Exception e) {
            return 0D;
        }
    }

    /**
     * 转换为Float类型
     */
    public static Float toFloat(Object val){
        return toDouble(val).floatValue();
    }

    /**
     * 转换为Long类型
     */
    public static Long toLong(Object val){
        return toDouble(val).longValue();
    }

    /**
     * 转换为Integer类型
     */
    public static Integer toInteger(Object val){
        return toLong(val).intValue();
    }

    /**
     * 验证短信吗是否一致
     * @param newCode
     * @param redisCode
     * @return
     */
    public static boolean smsValidateCode(String newCode, String redisCode){
        return StringUtils.equals(newCode, redisCode);
    }

    /**
     * 短信验证码是否在有效时间内
     * @param redisDate
     * @return
     */
    public static boolean smsValidateDate(String redisDate){
        Long differ =  new Date().getTime() - Long.parseLong(redisDate);
        return differ <= 600000;
    }

    /***
     * MYSQL数据库的字段类型转换为JAVA数据类型
     * @param sqlType
     * @return
     */
    public static String sqlType2JavaType(String sqlType) {
        if (sqlType.equalsIgnoreCase("bit")) {
            return "Boolean";
        } else if (sqlType.equalsIgnoreCase("tinyint")) {
            return "Byte";
        } else if (sqlType.equalsIgnoreCase("smallint")) {
            return "Short";
        } else if (sqlType.equalsIgnoreCase("int")) {
            return "Integer";
        } else if (sqlType.equalsIgnoreCase("bigint")) {
            return "Long";
        } else if (sqlType.equalsIgnoreCase("float")) {
            return "Float";
        } else if (sqlType.equalsIgnoreCase("decimal")
                || sqlType.equalsIgnoreCase("numeric")
                || sqlType.equalsIgnoreCase("real")
                || sqlType.equalsIgnoreCase("double")) {
            return "Double";
        } else if (sqlType.equalsIgnoreCase("money")
                || sqlType.equalsIgnoreCase("smallmoney")) {
            return "Double";
        } else if (sqlType.equalsIgnoreCase("varchar")
                || sqlType.equalsIgnoreCase("char")
                || sqlType.equalsIgnoreCase("nvarchar")
                || sqlType.equalsIgnoreCase("nchar")) {
            return "String";
        } else if (sqlType.equalsIgnoreCase("datetime")
                || sqlType.equalsIgnoreCase("date")) {
            return "Date";
        }

        else if (sqlType.equalsIgnoreCase("image")) {
            return "String";
        } else if (sqlType.equalsIgnoreCase("text")) {
            return "String";
        }
        return null;
    }

    public static String initcapColumnName(String str) {
        StringBuffer sb = new StringBuffer();
        String[] strArry = StringUtils.split(str,"_");
        if (strArry.length > 1){
            for (int i = 0; i < strArry.length; i++) {
                String col = strArry[i];
                if (i > 0) {
                    col = initcap(strArry[i]);
                }
                sb.append(col);
            }
        } else {
            sb.append(str);
        }

        return sb.toString();
    }

    public static String initcap(String str) {

        char[] ch = str.toCharArray();
        if(ch[0] >= 'a' && ch[0] <= 'z'){
            ch[0] = (char)(ch[0] - 32);
        }
        return new String(ch);
    }

    public static String bindAccount(String uaAccount, int uaType){
        String accountName = uaAccount;
        if(StringUtils.isBlank(uaAccount)){
            if(uaType == 1)
                accountName = "绑定微信";
            else if(uaType == 2)
                accountName = "绑定QQ";
            else if(uaType == 3)
                accountName = "绑定微博";
        }
        return accountName;
    }

    /***
     * 拼写数据库字段的属性,将"_"的后面一个字符变成大写,然后再将"_"去除,例如:first_nm,拼写成firstNm
     * @param field
     * @return
     */
    public static String spellField(String field){
        if(StringUtils.isBlank(field))
            return null;
        String feildNm = field.toLowerCase();
        String[] feildNmArr =  feildNm.split("_");
        if(feildNmArr != null && feildNmArr.length > 1){
            feildNm = "";
            for(int i = 0;i <  feildNmArr.length;i ++){
                String str = feildNmArr[i];
                if(i==0){
                    feildNm += str;
                }else{
                    feildNm += upperFirst(str);
                }
            }
        }
        return feildNm;
    }


    /**
     * 获取文件名
     * @author jamie
     * @param fileName1
     * @param fileName2
     * @return
     */
    public static String getFileNameSuffix(String fileName1, String fileName2){
        String fileName = fileName2;
        if (fileName1.lastIndexOf(".") > 0) {
            fileName = fileName1;
        }
        return fileName.substring(fileName.lastIndexOf("."));
    }

    /**
     * 根据字节数截取字符串
     * @param Str
     * @param charLength
     * @return
     */
    public static String substring(String Str, int charLength){
        String tmpStr = Str;
        if (Str.getBytes().length > charLength) {
            String finalStr = "";
            for (int i = 0; i < Str.length(); i++) {
                char  item =  Str.charAt(i);
                finalStr += item;
                if (finalStr.getBytes().length > charLength - 6) {
                    finalStr = finalStr.substring(0,finalStr.length() - 1);
                    break;
                }
            }
            tmpStr = finalStr + "...";
        }
        return tmpStr;
    }

    public static String replaceStr(String str) {
        Pattern pattern = Pattern.compile("^\"+|\"+$");
        Matcher matcher = pattern.matcher(str);
        return matcher.replaceAll("");
    }



//	public static String toImgsPath(String pics, boolean isApp){
//		if(StringUtils.isNotBlank(pics)){
//			String newImages = "";
//			String[] sArr = StringUtils.split(pics, ",");
//			for (int i = 0; i < sArr.length; i++) {
//				newImages += QiniuUtil.getImgPath(sArr[i], isApp) + ",";
//			}
//			if(StringUtils.isNotBlank(newImages))
//				newImages = newImages.substring(0, newImages.length()-1);
//			return newImages;
//		}
//		return pics;
//	}


    public static String StringFilter(String str) throws PatternSyntaxException {
        // 只允许字母和数字 // String regEx ="[^a-zA-Z0-9]";
        // 清除掉所有特殊字符
        String regEx="[`~!@#$%^&*()+=|{}':;',\\[\\].<>/?~！@#￥%……&*（）——+|{}【】‘；：”“’。，、？]";
        Pattern p = Pattern.compile(regEx);
        Matcher m = p.matcher(str);
        return m.replaceAll("").trim();
    }

    /**
     * 获取地址
     * @author jamie 2016年12月8日
     * @param scene
     * @param secondScene
     * @param province
     * @param city
     * @param detail
     * @return
     */
    public static String getAddress(Long scene, Integer secondScene, String province, String city, String detail){
        String address = "线上";
//		if(Activity.SCENE_OFFLINE.equals(scene)){
//			if(Activity.SECONDSCENE_INLAND.equals(secondScene)){
//				address = replaceCity(province, city);
//			}else if(Activity.SECONDSCENE_NATIONWIDE.equals(secondScene)){
//				address = "全国" + (StringUtils.isBlank(detail)?"":("-"+detail));
//			}else if(Activity.SECONDSCENE_FOREIGN.equals(secondScene)){
//				address = "海外" + (StringUtils.isBlank(detail)?"":("-"+detail));
//			}else{
//				address = replaceCity(province, city);
//			}
//		}
        return address;
    }

    /**
     * 替换掉“省”、“自治州”、“地区”、“市”等的显示
     * @author jamie 2016年12月8日
     * @return
     */
    public static String replaceCity(String province, String city){
        if(StringUtils.isBlank(province))
            province = "";
        else
            province = province.replace("市", "").replace("省", "").replace("壮族", "").replace("回族", "").replace("维吾尔", "").replace("自治区", "").replace("特别行政区", "");
        if(StringUtils.isBlank(city))
            city = "";
        else
            city = city.replace("市", "").replace("自治州", "").replace("地区", "");
        return province + "-" + city;
    }

    /**
     * 泛型对象List转ID List
     * @param list
     * @return
     */
    public static List<String> getIdFromList(List list) {
        // 变量
        List<String> returnList = Lists.newArrayList();
        // 前提条件
        if (null == list || 0 == list.size() || null == list.get(0)) {
            return null;
        }
// class对象
        Class<?> classType = list.get(0).getClass();
// 此JavaBean中所声明的所有字段
        Field[] fields = classType.getDeclaredFields();
// 循环
        for (int i = 0; i < list.size(); i++) {
// 拼接每一个对象的每一个字段
            for (Field field : fields) {
                if (field.getName().equals("id")){
                    field.setAccessible(true);
                    Object fieldValue;
// 得到指定对象上此 Field 表示的字段的值
                    try {
                        String valueStr = "";
                        fieldValue = field.get(list.get(i));
                        if (fieldValue instanceof Long) {
                            Long longValue = (Long) fieldValue;
                            valueStr = longValue.toString();
                        } else {
                            valueStr = (String) fieldValue;
                        }
                        returnList.add(valueStr);
                    } catch (IllegalArgumentException e) {
                        e.printStackTrace();
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    }
                } else {
                    continue;
                }
            }
        }
// 转换成字符串
        return returnList;
    }
    public static List<Object> getIdFromList(List list, String columnName) {
        // 变量
        List<Object> returnList = Lists.newArrayList();
        // 前提条件
        if (null == list || 0 == list.size() || null == list.get(0)) {
            return null;
        }
// class对象
        Class<?> classType = list.get(0).getClass();
// 此JavaBean中所声明的所有字段
        Field[] fields = classType.getDeclaredFields();
// 循环
        for (int i = 0; i < list.size(); i++) {
// 拼接每一个对象的每一个字段
            for (Field field : fields) {
                if (field.getName().equals(columnName)){
                    field.setAccessible(true);
                    Object fieldValue;
// 得到指定对象上此 Field 表示的字段的值
                    try {
                        Object valueStr = "";
                        fieldValue = field.get(list.get(i));
//						if (fieldValue instanceof Long) {
//							Long longValue = (Long) fieldValue;
//							valueStr = longValue;
//						} else {
//							valueStr = (String) fieldValue;
//						}
                        returnList.add(fieldValue);
                    } catch (IllegalArgumentException e) {
                        e.printStackTrace();
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    }
                } else {
                    continue;
                }
            }
        }
// 转换成字符串
        return returnList;
    }

    /**
     * 驼峰命名转下划线命名  CiqTradeNo  -> ciq_trade_no
     * @param para
     * @return
     */
    public static String humpToUnderline(String para) {
        StringBuilder sb = new StringBuilder(para);
        StringBuilder sbn = new StringBuilder(para);
        int temp = 0;// 定位
        String xhx = "_";
        String tmp = "";
        for (int i = 0; i < para.length(); i++) {
            if (Character.isUpperCase(para.charAt(i))) {
                tmp = "";
                int start = i + temp;
                if (i != 0) {
                    tmp = xhx;
                    start = start - 1;
                }
                sb.insert(start, tmp);
                temp += 1;
            }
        }
        return sb.toString().toLowerCase();
    }

    /**
     * 下划线转驼峰命名
     * @param para
     * @return
     */
    public static String underlineToHump(String para){
        StringBuilder result=new StringBuilder();
        String a[]=para.split("_");
        for(String s:a){
            if(result.length()==0){
                result.append(s.toLowerCase());
            }else{
                result.append(s.substring(0, 1).toUpperCase());
                result.append(s.substring(1).toLowerCase());
            }
        }
        return result.toString();
    }
    /**
     * 检查对象中的属性是否不为空
     * @param entity 要检查的实体对象
     * @param propertyArray  要检查的属性名字数组
     * @return true:不为空  false:为空
     */
    public static boolean checkEntityPropertyNotEmpty(Object entity,String[] propertyArray){
        if(entity == null || propertyArray == null || propertyArray.length == 0){
            return false;
        }
        JSONObject json = JSONObject.fromObject(entity);
        for(String property : propertyArray){
            if(json.get(property) == null || StringUtils.isBlank(json.get(property).toString()) || "null".equals(json.get(property).toString())){
                return false;
            }
        }
        return true;
    }

    /**
     * 对象为空，返回空字符串
     * @param obj 对象
     * @return
     */
    public static String objToStr(Object obj){
        if (null == obj) {
            return "";
        }
        if("null".equals(obj.toString().trim())){
            return "";
        }
        return obj.toString().trim();
    }

    public static boolean isNum(String str) {
        if (isEmpty(str)) {
            return false;
        }
        return str.matches("^[-+]?(([0-9]+)([.]([0-9]+))?|([.]([0-9]+))?)$");
    }

    /**
     * 将字符串转为List<String>
     * @param 	String  1,2,3
     * @return: List<String>
     */
    public static List<String> StringToList(String str){
        List<String> list = new ArrayList<String>();
        for (String string : str.split(",")) {
            list.add(StringUtils.objToStr(string));
        }
        return list;
    }

    /**
     * 将list 转换成字符
     * @param list
     * @return
     * @author SUNWENHAO
     * @date 2019年6月28日 下午1:16:52
     */
    public static String listToString(List<String> list){

        StringBuilder sb = new StringBuilder("");
        for (int i=0;i<list.size();i++) {
            sb.append(list.get(i));
            if(i != list.size()-1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /**
     * 判断对象是否为空 为空返回true
     * @param obj
     * @return
     * @throws
     */
    public static boolean isNullToObj(Object obj){
        if (null == obj) {
            return true;
        }
        if("null".equals(obj.toString().trim())){
            return true;
        }
        if ("".equals(obj.toString().trim())) {
            return true;
        }
        return false;
    }
    /**
     * 判断对象是否不为空 为空返回false
     * @param obj
     * @return
     * @throws
     */
    public static boolean isNotNullToObj(Object obj){
        if (null == obj) {
            return false;
        }
        if("null".equals(obj.toString().trim())){
            return false;
        }
        if ("".equals(obj.toString().trim())) {
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
//		String city = lbsToCity("113.576726","22.270715", new ErrorReason());
//		System.out.println(city);
    }

}
