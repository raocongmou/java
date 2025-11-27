package algorithm;

public class Demo01 {
    public static void main(String[] args) {
        /*
        * 自己实现parseInt方法的效果，将字符串形式的数据转成整数
        * 要求：
        *       字符串中只能是数字不能有其他字段
        *       最少一位，最多10位
        *       0不能开头
        * */
        // 1.定义一个字符串
        String str = "123456789";
        int num = 0;
        // 2.校验字符串
        if(!str.matches("[1-9]\\d{0,9}")) {
            System.out.println("数据格式不正确");
        } else {
            System.out.println("数据格式正确");
            for (int i = 0; i < str.length(); i++) {
                int c = str.charAt(i) - '0';
                num = num * 10 + c;
            }
        }
        System.out.println(num + 1);
    }
}
