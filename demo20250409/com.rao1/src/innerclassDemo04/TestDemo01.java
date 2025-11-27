package innerclassDemo04;

import java.util.ArrayList;
import java.util.Collection;

public class TestDemo01 {
    public static void main(String[] args) {
        Outer.Inner inner = new Outer.Inner();
        
        inner.play();
        
        // 使用对象引用访问(不推荐)
        inner.play();
        // 静态方法推荐使用类名访问
        Outer.Inner.study();
        
        Collection<String> collection = new ArrayList<>();
        collection.add("zhangsan");
        collection.add("lisi");
        collection.add("wangwu");
        collection.add("zhaoliu");
        
        for (String s: collection) {
            System.out.println("collection: " + s);
        }
        // lambda表达式
        collection.forEach(item -> System.out.println("item: " + item));
    }
}
