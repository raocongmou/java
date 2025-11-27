package demo01;

public class Test01 {
    public static void main(String[] args) {
        Objects o = new Objects();
        System.out.println(o.PI); // public 同包中不同类可以访问
        System.out.println(o.age); // 无修饰 同包中不同类可以访问
        // System.out.println(o.name); // private 同包中不同类不可以访问（报错）
        System.out.println(o.g); // protected 同包中不同类可以访问

        o.getObjects();
    }
}
