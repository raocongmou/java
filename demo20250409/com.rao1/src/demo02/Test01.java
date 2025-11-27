package demo02;

import demo01.Objects;

public class Test01 {
    public static void main(String[] args) {
        Objects o = new Objects();
        // System.out.println(o.name); // private 不同包下的子类 无法访问
        // System.out.println(o.age); // 无修饰 不同包下的子类 无法访问
        System.out.println(o.PI); // public 不同包下的子类 可以访问
        // System.out.println(o.g); // protected 不同包下的子类 无法访问(报错)
    }
}
