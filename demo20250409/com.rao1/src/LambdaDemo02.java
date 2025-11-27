import java.util.Arrays;
import java.util.Comparator;

public class LambdaDemo02 {
    public static void main(String[] args) {
        Integer[] arr3 = {5, 1, 7, 8, 3, 11, 22, 6, 9, 6};
        // Arrays.sort(arr3, new Comparator<Integer>() {
        //     @Override
        //     public int compare(Integer o1, Integer o2) {
        //         return o1 - o2;
        //     }
        // });
        // lambda表达式
        Arrays.sort(arr3, (Integer o1, Integer o2) -> {
                    return o1 - o2;
                }
        );
        // lambda省略
        // lambda省略规则
        // 1.参数类型可以省略不写
        // 2.如果只有一个参数，参数类型可以省略，同时()也可以省略。
        // 3.如果lambda表达式的方法体只有一行，大括号，分号，return可以省略不写，需要同时省略
        Arrays.sort(arr3, (o1, o2) -> o1 - o2);
    }
}
