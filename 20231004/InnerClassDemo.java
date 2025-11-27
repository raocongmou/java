import java.util.*;

public class InnerClassDemo {
    static private class InnerClass {
        public static void getInner() {
            System.out.println("静态内部类");
        }
        public String getString() {
            return "aaaaa";
        }
    }

    public static void main(String[] args) {
        InnerClassDemo.InnerClass.getInner();
        InnerClassDemo.InnerClass inner = new InnerClassDemo.InnerClass();
        String a = inner.getString();
        // System.out.println(a);

        Map<Integer, String> map = new HashMap<>();
        map.put(1, "zhangsan");
        map.put(2, "lisi");
        map.put(3, "wangwu");
        map.put(4, "a");
        String s = map.get(2);
        // System.out.println(s);
        map.remove(3);
        // System.out.println(map.size());
        // System.out.println(map.containsKey(2));
        // System.out.println(map.containsValue("wangwu"));
        Collection<String> collection = map.values();
        for(String collect : collection) {
            // System.out.println(collect);
        }
        Set<Integer> set = map.keySet();
        for(Integer keyset : set) {
            // System.out.println(map.get(keyset));
        }
        Set<Map.Entry<Integer, String>> entry = map.entrySet();
        Iterator<Map.Entry<Integer, String>> iterator = entry.iterator();
        while(iterator.hasNext()) {
            Map.Entry<Integer, String> node = iterator.next();
            System.out.println("key:" + node.getKey() + "\n" + "value:"+node.getValue());
        }
    }
}
