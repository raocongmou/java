package org.dromara.system.tools;


import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.URLUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.SmUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import org.dromara.system.enums.PDFTypeEnum;

import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

/**
 * 依赖
 * <dependency>
 * <groupId>cn.hutool</groupId>
 * <artifactId>hutool-core</artifactId>
 * <version>5.8.26</version>
 * </dependency>
 *
 * <dependency>
 * <groupId>cn.hutool</groupId>
 * <artifactId>hutool-http</artifactId>
 * <version>5.8.26</version>
 * </dependency>
 *
 * <dependency>
 * <groupId>cn.hutool</groupId>
 * <artifactId>hutool-json</artifactId>
 * <version>5.8.26</version>
 * </dependency>
 */


public class HttpAPIXsx {

    private final String CLIENTID = "e5cd7e4891bf95d1d19206ce24a7b32e";
    private String TOKEN = "";
    private String BASEURL = "";

    public HttpAPIXsx(String baseUrl, String token) {
        this.TOKEN = token;
        this.BASEURL = baseUrl;
    }

    // 新增GET请求方法
    public JSONObject get(String url, Map<String, Object> params) {
        String body = HttpRequest.get(url)
            .header("Authorization", "Bearer " + TOKEN)
            .header("Clientid", CLIENTID).form(params).execute().body();
        //body转为JSON对象
        JSONObject parseObj = JSONUtil.parseObj(body);
        return parseObj;
    }

    // 新增POST请求方法
    public JSONObject post(String url, Map<String, Object> params) {
        String body = HttpRequest.post(url)
            .header("Authorization", "Bearer " + TOKEN)
            .header("Clientid", CLIENTID).form(params).execute().body();
        //body转为JSON对象
        JSONObject parseObj = JSONUtil.parseObj(body);
        return parseObj;
    }

    /**
     * 获取用户信息
     *
     * @return
     */
    public JSONObject getUserInfo() {
        String url = BASEURL + "/api/system/outpage/getUserinfo";
        return this.get(url, null);
    }

    /**
     * 获取跳转地址的参数
     * @param query
     * @return
     */
    public String getQueryString(JSONObject query) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String timestamp = LocalDateTime.now().format(format);
        String userId = Convert.toStr(query.get("userId"));
        String key = "ddb9204bc63c42049b1cad68aaad3ea0";
        String token = Convert.toStr(query.get("token"));
//        String sign = SecureUtil.md5(key + userId.toUpperCase() + timestamp).toUpperCase();
        String sign = SmUtil.sm3(key + userId.toUpperCase() + timestamp).toUpperCase();
        query.set("sign", sign);
        query.set("timestamp", timestamp);

        String s = URLUtil.buildQuery(query, CharsetUtil.CHARSET_UTF_8);
//        String url = BASEURL + "/connect/auth?token=" + token
//            + "&userId=" + userId
//            + "&timestamp=" + timestamp
//            + "&sign=" + sign;
        return s;
    }
}
