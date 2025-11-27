package regexDemo06;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo06 {
    /*
    * 贪婪爬取 尽可能多的获取匹配数据
    * 例：ab+
    * 非贪婪爬取 尽可能少的获取匹配数据
    * 例：ab+?
    *
    * */
    public static void main(String[] args) {
        String s = "Java自从95年间世以来，abbbbbbbbbbbbaaaaaaaaaaaaaaaaaa" +
                "经历了很多版本，目前企业中用的最多的是Java8和Java11，因为这两个是长期支持版本，" +
                "下一个长期支持版本是Java17，相信在未来不久Java17也会逐渐登上历史舞台";
        // String regex = "ab+";
        String regex = "ab+?";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(s);
        while(matcher.find()) {
            System.out.println(matcher.group());
        }
    }
}
