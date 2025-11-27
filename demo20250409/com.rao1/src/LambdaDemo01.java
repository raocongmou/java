import java.util.Arrays;
import java.util.Comparator;

public class LambdaDemo01 {
    public static void main(String[] args) {
        Integer[] arr3 = {5, 1, 7, 8, 3, 11, 22, 6, 9, 6};
        // Arrays.sort(arr3, new Comparator<Integer>() {
        //     @Override
        //     public int compare(Integer o1, Integer o2) {
        //         return o1 - o2;
        //     }
        // });
        // lambda简写 jdk8出现的形式
        // 注意：lambda表达式可以用来简化匿名内部类的书写
        // lambda表达式只能简化函数试接口的匿名内部类的写法
        // 什么是函数式接口：函数式接口就是指接口中只能存在一个非重写的方法
        Arrays.sort(arr3, (Integer o1, Integer o2) -> {
            return o1 - o2;
        });
        System.out.println(Arrays.toString(arr3));
        method(() ->{
                System.out.println("正在游泳~~");
            }
        );
    }
    
    public static void method(Swim s) {
        s.swimming();
    }
    // @FunctionalInterface
    interface Swim {
        void swimming();
    }
}
