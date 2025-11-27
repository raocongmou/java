package CollectionDemo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Consumer;

public class Demo03 {
    public static void main(String[] args) {
        Collection<String> collection = new ArrayList<>();
        collection.add("abc");
        collection.add("def");
        collection.add("hjk");
        // for (String s: collection) {
        //     s = "111";
        // }
        // System.out.println(collection);
        collection.forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });
        // lambda
        collection.forEach(s -> System.out.println(s));
    }
}
