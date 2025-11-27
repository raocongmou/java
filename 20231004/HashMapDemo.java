import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {
    // HashMap 集合存储的数据可以重复
    // 不能直接遍历  需要转化成Set才能遍历
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap();
        map.put(1, "aaa");
        map.put(2, "bbb");
        map.put(3, "ccc");
        map.put(4, "aaa");
        Set<Integer> set = map.keySet();
        Iterator<Integer> iterator = set.iterator();
        while(iterator.hasNext()) {
            Integer value = iterator.next();
            System.out.println("value:" + map.get(value));
        }
        // 自定义数据类型
        Map<Integer, Student> map1 = new HashMap<>();
        map1.put(1, new Student("zhangsi"));
        map1.put(2, new Student("zhangsan"));
        map1.put(3, new Student("zhangA"));
        Set<Integer> set1 = map.keySet();
        Iterator<Integer> iterator1 = set1.iterator();
        while (iterator1.hasNext()) {
            Integer integer = iterator1.next();
            System.out.println("value" + map1.get(integer));
        }
    }
}

class Student {
    String name;

    public Student(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                '}';
    }
}