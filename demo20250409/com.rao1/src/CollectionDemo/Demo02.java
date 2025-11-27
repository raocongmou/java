package CollectionDemo;

import java.util.ArrayList;
import java.util.Collection;

public class Demo02 {
    public static void main(String[] args) {
        Collection<Student> c = new ArrayList<>();
        Student s1 = new Student("张三", 19);
        Student s2 = new Student("李四", 20);
        Student s3 = new Student("王五", 22);
        
        c.add(s1);
        c.add(s2);
        c.add(s3);
        Student s4 = new Student("张三", 19);
        System.out.println(c.contains(s4));
    }
}
