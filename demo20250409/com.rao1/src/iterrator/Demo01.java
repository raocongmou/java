package iterrator;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Demo01 {
    public static void main(String[] args) {
        Collection<String> c = new ArrayList<>();
        c.add("你");
        c.add("三");
        c.add("连");
        c.add("了");
        c.add("吗");
        Iterator<String> iterator = c.iterator();
        System.out.println(iterator);
        boolean hasValue = iterator.hasNext();
        System.out.println(hasValue);
        while(hasValue) {
            String str = iterator.next();
            // System.out.println(str);
        }
    }
}
