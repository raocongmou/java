package demo01;

public class Objects {
    private String name;
    int age;
    public final double PI = 3.1415926;
    protected final double g = 10.98;

    public Objects() {
    }

    public Objects(String name, int age) {
        this.name = name;
        this.age = age;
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

    public double getPI() {
        return PI;
    }

    public double getG() {
        return g;
    }

    public void getObjects() {
        System.out.println(name); // private 同一个类中可以访问
        System.out.println(age); // 无修饰 同一个类中可以访问
        System.out.println(PI); // public 同一个类中可以访问
        System.out.println(g); // protected 同一个类中可以访问
    }
}
