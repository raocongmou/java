package regexDemo04;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo04 {
    public static void main(String[] args) {
        String s = "来黑马程序员学习Java，" +
                "电话:18512516758，18512508907" +
                "或者联系邮箱:boniu@itcast.cn，" +
                "座机电话:01036517895，010-98951256" +
                "邮箱:bozai@itcast.cn，" +
                "热线电话:400-618-9090，400-618-4000，4006184000，4006189090";
        String regex = "(1[3-9]\\d{9})" +
                "|(\\w+@[\\w&&[^_]]{2,6}(\\.[a-zA-Z]{2,3}){1,2})" +
                "|(0\\d{2,3}-?[1-9]\\d{4,9})" +
                "|(400-?[1-9]\\d{2}-?[1-9]\\d{3})";
        // 1.获取正则表达式的对象
        Pattern p = Pattern.compile(regex);
        // 2.获取文本匹配器
        // 利用m去读取s,会按照p的规则找到里面的小串
        Matcher matcher = p.matcher(s);
        System.out.println(matcher);
        // 3.利用循环获取每一个数据
        // while(matcher.find()) {
        //     String str = matcher.group();
        //     System.out.println(str);
        // }
    }
}
