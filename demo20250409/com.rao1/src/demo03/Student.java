package demo03;

public class Student {
    private String name;
    private int age;

    // 构造代码块
    // 1.写在成员位置的代码块
    // 2.作用：可以把多个构造方法中重复的代码抽取出来
    // 3.执行时机：我们在创建本类对象的时候会先执行构造代码块再执行构造方法
    {
        System.out.println("代码块执行语句");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Student(String name, int age) {
        System.out.println("有参构造方法被执行");
        this.name = name;
        this.age = age;
    }

    public Student() {
        System.out.println("无参构造方法被执行");
    }
}
