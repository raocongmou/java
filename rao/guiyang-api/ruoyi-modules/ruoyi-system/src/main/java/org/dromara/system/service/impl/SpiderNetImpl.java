package org.dromara.system.service.impl;


import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.json.Json;
import java.util.HashMap;
import java.util.Map;

/**
 * 请求工作流专用的类
 */
@RequiredArgsConstructor
@Service
public class SpiderNetImpl {
    @Autowired
    private final RestTemplate restTemplate;
    @Autowired
    private final HttpServletRequest request;

    /**
     * post请求其他微服务接口
     * @param url
     * @param map
     * @return
     */
    public ResponseEntity<String> post(String url, Map<String, Object> map){
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);
        httpHeaders.set("Authorization", request.getHeader("Authorization"));
        httpHeaders.set("Clientid", request.getHeader("Clientid"));
        HttpEntity<String> stringHttpEntity = new HttpEntity<>(JSONUtil.toJsonStr(map), httpHeaders);
        return restTemplate.postForEntity(url, stringHttpEntity, String.class);
    }

    /**
     * 通用提交审批
     *
     * @param url        审批流中对应的url
     * @param jsonObject 请求参数
     * @return
     */
    public ResponseEntity<String> submitapproval(String url, JSONObject jsonObject){
        //1.添加审批表数据
        HashMap<String, Object> map = new HashMap<>();
        map.put("docentry",jsonObject.getBigInteger("docentry"));
        map.put("payno", jsonObject.getStr("payno"));
        map.put("dueamount", jsonObject.getBigDecimal("dueamount"));
        ResponseEntity<String> post = this.post(url, map);
        JSONObject postjson = JSONUtil.parseObj(post.getBody());
        JSONObject postdata = postjson.getJSONObject("data");

        //2.添加审批流数据
        System.out.println(post);
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("tableName",jsonObject.getStr("tableName"));
        map2.put("businessKey", postdata.getStr("id"));
        JSONObject variables = jsonObject.getJSONObject("variables");
        variables.set("dueamount", jsonObject.getBigDecimal("dueamount"));
        map2.put("variables", variables.toBean(HashMap.class));
        ResponseEntity<String> post1 = this.post("http://127.0.0.1:8080/workflow/task/startWorkFlow", map2);
        JSONObject post1json = JSONUtil.parseObj(post1.getBody());
        JSONObject post1data = post1json.getJSONObject("data");
//        System.out.println("http://127.0.0.1:8080/workflow/task/getTaskById/" + post1data.getStr("taskId"));
//        ResponseEntity<String> getTaskByIdre = restTemplate.getForEntity("http://127.0.0.1:8080/workflow/task/getTaskById/" + post1data.getStr("taskId"), String.class);
//        JSONObject getTaskByIdrejson = JSONUtil.parseObj(getTaskByIdre.getBody());

//        System.out.println(getTaskByIdre);

        //3.提交审批
        HashMap<String, Object> map3 = new HashMap<>();

        map3.put("messageType",jsonObject.get("messageType"));
        map3.put("taskId",post1data.getStr("taskId"));
        map3.put("taskVariables", variables);
        ResponseEntity<String> post2 = this.post("http://127.0.0.1:8080/workflow/task/completeTask", map3);
        System.out.println(post2);
        return post2;
    }
}
