package CollectionDemo;

import java.util.ArrayList;
import java.util.List;

public class Demo04 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        // list.remove(1);
        // 手动装箱
        Integer a = Integer.valueOf(1);
        list.remove(a);
        System.out.println(list);
    }
}
