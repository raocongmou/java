package extendsDemo;

public class Student extends Person{
    public Student() {
        // 只允许放在第一行
        super();
        System.out.println("子类的无参构造");
    }
}
