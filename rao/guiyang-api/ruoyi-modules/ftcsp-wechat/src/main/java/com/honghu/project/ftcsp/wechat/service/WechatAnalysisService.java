package com.honghu.project.ftcsp.wechat.service;


import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.honghu.project.ftcsp.wechat.config.WechatConfig;
import com.honghu.project.ftcsp.wechat.model.query.VisitPageQuery;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.redis.utils.RedisUtils;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
@Slf4j
public class WechatAnalysisService {

    private WechatAccessTokenService wechatAccessTokenService;

    private WechatConfig wechatConfig;


    public WechatAnalysisService(WechatAccessTokenService wechatAccessTokenService, WechatConfig wechatConfig) {
        this.wechatAccessTokenService = wechatAccessTokenService;
        this.wechatConfig = wechatConfig;
    }

    @PostConstruct
    public void init() {
        countLastDayVisitPageNum();
    }

    @Scheduled(cron = "0 0 0 * * ?")
    public void countLastDayVisitPageNum() {

        // 微信文档中写到,最多查询昨日的访问量
        LocalDate yesterday = LocalDate.now().minusDays(1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        String date = yesterday.format(formatter);

        Integer yesterdayCount = RedisUtils.getCacheObject("wechat:visit:page:num:" + date);

        if (yesterdayCount != null) {
            return;
        }

        // 昨日小程序访问量
        yesterdayCount = getWeAnalysisAppIdDailySummaryTrend(date, date);
        if(yesterdayCount == null){
            log.error("[错误]获取昨日小程序访问量失败");
            return;
        }
        // 历史小程序访问总量
        Integer count = RedisUtils.getCacheObject("wechat:visit:page:num");
        // 设置历史访问总量
        RedisUtils.setCacheObject("wechat:visit:page:sum", count == null ? yesterdayCount : count + yesterdayCount);
        // 设置昨日访问量
        RedisUtils.setCacheObject("wechat:visit:page:num:" + date, yesterdayCount);
    }


    /**
     * {
     * "ref_date": "20170313",
     * "list": [
     * {
     * "page_path": "pages/main/main.html",
     * "page_visit_pv": 213429,
     * "page_visit_uv": 55423,
     * "page_staytime_pv": 8.139198,
     * "entrypage_pv": 117922,
     * "exitpage_pv": 61304,
     * "page_share_pv": 180,
     * "page_share_uv": 166
     * },
     * {
     * "page_path": "pages/linedetail/linedetail.html",
     * "page_visit_pv": 155030,
     * "page_visit_uv": 42195,
     * "page_staytime_pv": 35.462395,
     * "entrypage_pv": 21101,
     * "exitpage_pv": 47051,
     * "page_share_pv": 47,
     * "page_share_uv": 42
     * },
     * {
     * "page_path": "pages/search/search.html",
     * "page_visit_pv": 65011,
     * "page_visit_uv": 24716,
     * "page_staytime_pv": 6.889634,
     * "entrypage_pv": 1811,
     * "exitpage_pv": 3198,
     * "page_share_pv": 0,
     * "page_share_uv": 0
     * },
     * {
     * "page_path": "pages/stationdetail/stationdetail.html",
     * "page_visit_pv": 29953,
     * "page_visit_uv": 9695,
     * "page_staytime_pv": 7.558508,
     * "entrypage_pv": 1386,
     * "exitpage_pv": 2285,
     * "page_share_pv": 0,
     * "page_share_uv": 0
     * },
     * {
     * "page_path": "pages/switch-city/switch-city.html",
     * "page_visit_pv": 8928,
     * "page_visit_uv": 4017,
     * "page_staytime_pv": 9.22659,
     * "entrypage_pv": 748,
     * "exitpage_pv": 1613,
     * "page_share_pv": 0,
     * "page_share_uv": 0
     * }
     * ]
     * }
     *
     * @param beginDate
     * @param endDate
     * @return
     */
    public Integer getWeAnalysisAppIdDailySummaryTrend(String beginDate, String endDate) {
        // 获取accessToken
        String accessToken = wechatAccessTokenService.getWechatMpAccessToken(wechatConfig.getMpAppId());
        if(StringUtils.isEmpty(accessToken)){
            log.error("[严重]获取accessToken失败");
            return null;
        }
        String url = "https://api.weixin.qq.com/datacube/getweanalysisappidvisitpage?access_token=" + accessToken;

        VisitPageQuery visitPageQuery = new VisitPageQuery();
        visitPageQuery.setBeginDate(beginDate);
        visitPageQuery.setEndDate(endDate);

        String body = HttpUtil.createPost(url).contentType("application/json").
            body(JSONObject.toJSONString(visitPageQuery)).execute().body();

        JSONObject jsonObject = JSON.parseObject(body);
        if (StringUtils.isEmpty(jsonObject.getString("list"))) {
            log.error("[错误]获取小程序访问页面数据失败:{}", jsonObject.toJSONString());
            return null;
        }
        JSONArray list = jsonObject.getJSONArray("list");

        if(CollectionUtils.isEmpty(list)){
            return 0;
        }

        // 使用流式操作累加
        return list.stream()
            .mapToInt(obj -> ((JSONObject) obj).getIntValue("page_visit_pv"))
            .sum();


    }


}
