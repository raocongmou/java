package lambdaExcecise;

import java.util.Arrays;
import java.util.Comparator;

public class Test {
    public static void main(String[] args) {
        // 创建三个女朋友对象
        GirlFriend gf1 = new GirlFriend("xiao ming", 18, 1.66);
        GirlFriend gf2 = new GirlFriend("xiao tang", 19, 1.72);
        GirlFriend gf3 = new GirlFriend("xiao liu", 19, 1.78);
        GirlFriend gf4 = new GirlFriend("xiao liu", 19, 1.78);
        
        // 2.定义数组存储女朋友的信息
        GirlFriend[] arr = {gf1, gf2, gf3, gf4};
        
        // 3.利用Arrays中的sort方法进行排序
        // 匿名内部类 lambda表达式
        Arrays.sort(arr, new Comparator<GirlFriend>() {
            @Override
            public int compare(GirlFriend o1, GirlFriend o2) {
                // 按照年龄的大小进行排序，年龄一样，按照身高排序，身高一样按照姓名的字母进行排序
                double temp = o1.getAge() - o2.getAge();
                temp = temp == 0 ? o1.getHeight() - o2.getHeight() : temp;
                temp = temp == 0 ? o1.getName().compareTo(o2.getName()) : temp;
                if(temp >= 0) {
                    return 1;
                } else {
                    return -1;
                }
            }
        });
        System.out.println(Arrays.toString(arr));
    }
}
