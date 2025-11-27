package regexDemo02;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo02 {
    public static void main(String[] args) {
        String str = "Java自从95年问世以来，经历了很多版本，目前企业中用的最多的是Java8和Java11，" + "因为这两个是长期支持版本，\n" +
                "下一个长期支持版本是Java17，相信在未来不久Java17也会逐渐登上历史舞台";
        // Pattern 表示正则表达式
        // Matcher 文本匹配器，作用按照正则表达式的规则去读取字符串，从头开始读取
        // 在大串中去找符合匹配规则的子串
        // 获取正则表达式的对象
        Pattern compile = Pattern.compile("Java\\d{0,2}");
        // 获取文本匹配器的对象
        Matcher matcher = compile.matcher(str);

        while(matcher.find()) {
            String s = matcher.group();
            System.out.println(s);
        }
        //
        // // 拿着文本匹配器
        // boolean b = matcher.find();
        //
        // String s1 = matcher.group();
        // System.out.println(s1);
    }
}
