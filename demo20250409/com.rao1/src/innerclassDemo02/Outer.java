package innerclassDemo02;

public class Outer {
    int a = 10;
    static class Inner {
        public void show() {
            Outer outer = new Outer();
            // System.out.println(a);
            System.out.println(outer.a);
            System.out.println(this);
            System.out.println(outer);
            // System.out.println(Outer.this.a);
        }
    }
    static void show1() {
        // System.out.println(a);
    }
}
