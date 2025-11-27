import java.util.Vector;

public class VectorTest {
    public static void main(String[] args) {
        Vector vector = new Vector(6);
        for(int i = 0; i < 7; i++) {
            vector.add(i);
        }
        System.out.println("vector" + vector);
    }
}
