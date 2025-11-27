package regexDemo05;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo06 {
    public static void main(String[] args) {
        String str = "Java自从95年问世以来，经历了很多版本，目前企业中用的最多的是Java8和Java11，" + "因为这两个是长期支持版本，\n" +
                "下一个长期支持版本是JAva17，相信在未来不久Java17也会逐渐登上历史舞台Java19";
        // ?i 匹配不区分大小写
        // String regex1 = "((?i)Java)(?=8|11|17)"; // 匹配时不返回?=后面的内容
        // String regex2 = "((?i)Java)(?:8|11|17)"; // 匹配时返回?:后面的内容
        String regex3 = "((?i)Java)(?!8|11|17)"; // 匹配时返回?!后面的内容再取反 // Java（第一个）  Java（最后一个Java19）
        Pattern p = Pattern.compile(regex3);
        Matcher m = p.matcher(str);
        while(m.find()) {
            String g = m.group();
            System.out.println(g);
        }
    }
}
