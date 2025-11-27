import java.util.Comparator;
import java.util.TreeSet;

public class TreeSetDemo02 {
    public static void main(String[] args) {
        WuGui wuGui1 = new WuGui(210);
        WuGui wuGui2 = new WuGui(190);
        WuGui wuGui3 = new WuGui(350);
        WuGui wuGui4 = new WuGui(100);
        TreeSet<WuGui> treeSet = new TreeSet<>(new Comparator<WuGui>() {
            @Override
            public int compare(WuGui w1, WuGui w2) {
                return w1.age - w2.age;
            }
        });
        treeSet.add(wuGui1);
        treeSet.add(wuGui2);
        treeSet.add(wuGui3);
        treeSet.add(wuGui4);
        for(WuGui wuGui : treeSet) {
            System.out.println(wuGui);
        }
    }
}

class WuGui {
    int age;

    public WuGui(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "乌龟[" +
                "age=" + age +
                ']';
    }
}