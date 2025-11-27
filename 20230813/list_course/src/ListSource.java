import java.util.ArrayList;

public class ListSource {
    public static void main(String[] args) {
        ArrayList list = new ArrayList();
        int[] arr = new int []{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        // for(int i: arr) {
        //     list.add(i);
        // }
        for(int i = 1; i <= arr.length; i++) {
            list.add(i);
        }
        System.out.println("list:" + list);

    }
}
