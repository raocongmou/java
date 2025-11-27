package innerclassDemo01;

public class Test {
    public static void main(String[] args) {
        // Outer.Inner oi = new Outer().new Inner();
        // System.out.println(oi);

        Outer outer = new Outer();
        Object inner = outer.getInstance();
        System.out.println(outer.getInstance());
        System.out.println(inner);
    }
}
