import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionTest {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("1");
        list.add("5");
        list.add("3");
        list.add("9");
        // 将List集合转化成线程安全的集合
        Collections.synchronizedCollection(list);
        Collections.sort(list);
        for(String string : list) {
            System.out.println(string);
        }
        List<WuGui2> list1 = new ArrayList<>();
        list1.add(new WuGui2(2000));
        list1.add(new WuGui2(1000));
        list1.add(new WuGui2(1500));
        list1.add(new WuGui2(3000));
        list1.add(new WuGui2(1300));
        Collections.sort(list1);
        for(WuGui2 wuGui2 : list1) {
            System.out.println(wuGui2);
        }
    }
}

class WuGui2 implements Comparable<WuGui2> {
    int age;

    public WuGui2(int age) {
        this.age = age;
    }

    @Override
    public int compareTo(WuGui2 w) {
        return w.age - this.age;
    }

    @Override
    public String toString() {
        return "WuGui2{" +
                "age=" + age +
                '}';
    }
}