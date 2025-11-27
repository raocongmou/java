package org.dromara.system.utils;

import cn.hutool.core.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.dromara.system.domain.AcctExchangerate;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Slf4j
public class ExchangeRateCrawlerUtils {

    private static final OkHttpClient CLIENT = new OkHttpClient();
    private static final String URL = "https://www.boc.cn/sourcedb/whpj/?utm_source=amz520.com";

    private static final Long ISLATEST = 1l;

    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
    public static void main(String[] args) {
        List<AcctExchangerate> rates = crawlExchangeRates();
        rates.forEach(System.out::println);
    }

    public static List<AcctExchangerate> crawlExchangeRates()  {
        Request request = new Request.Builder()
            .url(URL)
            .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/53.36 (KHTML, like Gecko) Chrome/114.0.0.0 Safari/537.36")
            .build();

        try (Response response = CLIENT.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                log.error("请求失败：" + response.code());
                return Collections.emptyList();
            }

            String html = response.body().string();
            return parseHtml(html);
        } catch (IOException e) {
            log.error("请求失败：" + e.getMessage());
        }
        return Collections.emptyList();
    }

    private static List<AcctExchangerate> parseHtml(String html) {
        List<AcctExchangerate> rates = new ArrayList<>();
        Document doc = Jsoup.parse(html);

        // 定位真正的汇率表格（第二个表格）
        Elements tables = doc.select("table");
        if (tables.size() < 2) {
            throw new IllegalArgumentException("未找到汇率表格");
        }
        Element rateTable = tables.get(1); // 第二个表格是汇率数据

        // 提取表头（跳过可能的空行，直接取th）
        Elements headers = rateTable.select("tr:first-child th");
        List<String> headerList = headers.eachText();

        // 提取数据行（过滤掉表头行和空行）
        Elements rows = rateTable.select("tr:has(td)");
        for (Element row : rows) {
            Elements tds = row.select("td");
            if (tds.size() != headerList.size()) {
                continue; // 跳过格式异常的行
            }

            AcctExchangerate rate = new AcctExchangerate();
            rate.setCurrencycode(tds.get(0).text());

            // 提取数值字段，处理空值
            BigDecimal rateforrmb1 = parseBigDecimal(tds.get(1).text());
            if (ObjectUtil.isNotEmpty(rateforrmb1)) {
                rateforrmb1 = rateforrmb1.divide(BigDecimal.valueOf(100), 8, RoundingMode.HALF_UP);
            }
            rate.setRateforrmb1(rateforrmb1);
            //rate.setCashBuyingRate(parseBigDecimal(tds.get(2).text()));
            BigDecimal rateforrmb3 = parseBigDecimal(tds.get(3).text());
            if (ObjectUtil.isNotEmpty(rateforrmb3)) {
                rateforrmb3 = rateforrmb3.divide(BigDecimal.valueOf(100), 8, RoundingMode.HALF_UP);
            }
            rate.setRateforrmb3(rateforrmb3);
            //rate.setCashSellingRate(parseBigDecimal(tds.get(4).text()));
            //rate.setBocRate(parseBigDecimal(tds.get(5).text()));
            rate.setIsLatest(Math.toIntExact(ISLATEST));

            // 提取日期和时间（拆分日期和时间）
            String dateTimeStr = tds.get(6).text(); // 格式：2025.05.19 10:33:59

            // 直接设置为LocalDateTime类型（若实体类字段为String，则转为指定格式字符串）
            try {
                rate.setReleaseTime((DATE_FORMAT.parse(dateTimeStr))); // 假设releaseTime为LocalDateTime类型
            } catch (ParseException e) {
                log.error("设置时间异常");
            }


            rates.add(rate);
        }

        return rates;
    }

    private static BigDecimal parseBigDecimal(String value) {
        return value.isEmpty() ? null : new BigDecimal(value);
    }

}
