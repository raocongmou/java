package CollectionDemo;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Demo05 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("aaa");
        list.add("bbb");
        list.add("ccc");
        // 迭代器遍历
        ListIterator<String> listIterator = list.listIterator();
        while(listIterator.hasNext()) {
            String next = listIterator.next();
            if(next == "bbb") {
                listIterator.add("eee");
            }
        }
        
        System.out.println(list);
    }
}
