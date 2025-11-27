package rao.congmou;

import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;

public class CollectionPractice {

    @Test
    public void immutableTest() {
        // 创建不可变集合
        List<String> list = List.of("张三", "李四", "王五", "赵六");
        System.out.println(list.get(0));
        System.out.println(list.get(1));
        System.out.println(list.get(2));
        System.out.println(list.get(3));
        System.out.println(list);
        for (String str : list) {
            System.out.println(str);
        }
        System.out.println("--------------------------------------------");
        Iterator<String> iterator = list.iterator();

        while (iterator.hasNext()) {
            String next = iterator.next();
            System.out.println(next);
        }
        list.remove(1);
    }

    @Test
    public void immutableSetTest() {
        // 创建不可变集合
        Set<String> set = Set.of("张三", "张三", "李四", "王五", "赵六");
        System.out.println(set);
    }

    @Test
    public void immutableMapTest() {
        Map<String, String> map = Map.of("110", "警察", "119", "火警", "120", "救护车");
        System.out.println("map = " + map);
        System.out.println(map.get("110"));
        System.out.println("-------------------------------");
        Set<Map.Entry<String, String>> entrySet = map.entrySet();
        System.out.println("entrySet: " + entrySet);
        for (Map.Entry<String, String> entry : entrySet) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        // lambda表达式
        System.out.println("--------------------------------------");
        entrySet.forEach(new Consumer<Map.Entry<String, String>>() {
            @Override
            public void accept(Map.Entry<String, String> entry) {
                System.out.println(entry.getKey() + " = " + entry.getValue());
            }
        });

        // lambda表达式-缩写
        System.out.println("--------------------------------------");
        entrySet.forEach(entry -> System.out.println(entry.getKey() + " = " + entry.getValue()));
    }

    @Test
    public void connectionsTest() {
        ArrayList<String> list = new ArrayList<>();
        list.add("999");
        Collections.addAll(list, "123", "456", "addd", "rrr");
        System.out.println(list);
        Collections.shuffle(list);
        System.out.println("---------------------------------");
        System.out.println(list);
    }

    @Test
    public void streamTest() {
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "123", "456", "addd", "rrr", "张三");
        System.out.println("list.stream(): " + list.stream());
        list.stream().forEach(s -> System.out.println(s));

        HashMap<String, Integer> hs = new HashMap<>();
        hs.put("aaa", 111);
        hs.put("bbb", 222);
        hs.put("ccc", 333);
        hs.put("ddd", 444);
        hs.keySet().stream().forEach(s -> System.out.println("哈希键: " + s));
        hs.values().stream().forEach(s -> System.out.println("哈希值: " + s));
        hs.entrySet().stream().forEach(s -> System.out.println("哈希键值对: " + s));

        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        Arrays.stream(arr1).forEach(s -> System.out.println("Arrays: " + s));

        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);

        int sum = list1.stream().filter(f -> f % 2 == 0).mapToInt(n -> n * n).sum();
        System.out.println("sum: " + sum);

        ArrayList<String> list2 = new ArrayList<>();
        Collections.addAll(list2, "张无忌", "周芷若", "赵敏", "张强", "张三丰", "张翠山", "张良", "王二麻子", "谢广坤");
        list2.stream().skip(3).limit(3).forEach(name -> System.out.println("name: " + name));

        ArrayList<String> list3 = new ArrayList<>();
        Collections.addAll(list3, "张无忌-19", "周芷若-30", "赵敏-33", "张强-99", "张三丰-120", "张翠山-90", "张良-3000", "王二麻子-100", "谢广坤-20");
        list3.stream().map(new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                String split = s.split("-")[1];
                int age = Integer.parseInt(split);
                return age;
            }
        }).forEach(System.out::println);

        System.out.println("-=======================================================-");

        List<String> list4 = new ArrayList<>();
        Collections.addAll(list4, "张无忌-19", "周芷若-30", "赵敏-33", "张强-99", "张三丰-120", "张翠山-90", "张良-3000", "王二麻子-100", "谢广坤-20");

        System.out.println(list4);
        Object[] array = list4.stream().toArray();
        System.out.println(Arrays.toString(array));
        System.out.println("111111: " + array);
    }

    @Test
    public void test01() {
        // String[] strArr = new String[9];
        // System.out.println(Arrays.toString(strArr));
        List<String> list = new ArrayList<>();
        Collections.addAll(list, "张无忌-19", "周芷若-30", "赵敏-33", "张强-99", "张三丰-120", "张翠山-90", "张良-3000", "王二麻子-100", "谢广坤-20");
        String[] arr = list.stream().toArray(value -> new String[value]);
    }

}
