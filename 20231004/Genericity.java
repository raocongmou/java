import java.util.*;

public class Genericity {
    public static void main(String[] args) {
        // List<Animal> list = new ArrayList<Animal>();
        // Bird b = new Bird();
        // Fish f = new Fish();
        // list.add(b);
        // list.add(f);
        // Iterator<Animal> iterator = list.iterator();
        // if(iterator.hasNext()) {
        //     Animal a = iterator.next();
        //     a.move();
        //     // Bird bird = (Bird) iterator.next();
        //     // bird.sing();
        // }
        // for(Animal animal : list) {
        //     animal.move();
        //     if(animal instanceof Bird) {
        //         Bird bird = (Bird) animal;
        //         bird.sing();
        //     }
        // }
        // char [] arr =  {'1', '2'};
        // List<String> str = new ArrayList<>();
        // str.add("aaaa");
        // str.add(new Animal());
        // HashSet存储数据无序不可重复
        Set<String> set = new HashSet<>();
        set.add("hello1");
        set.add("hello2");
        set.add("hello3");
        set.add("hello1");
        set.add("hello1");
        set.add("hello4");
        for(String s : set) {
            System.out.println(s);
        }
        // treeSet存储时无序不可重复,取出时会自动排序
        Set<String> treeSet = new TreeSet<>();
        treeSet.add("G");
        treeSet.add("B");
        treeSet.add("F");
        treeSet.add("A");
        treeSet.add("C");
        treeSet.add("H");
        treeSet.add("F");
        for(String s : treeSet) {
            System.out.println(s);
        }
    }
}

class Animal {
    public void move() {
        System.out.println("动物在移动!");
    }
}

class Bird extends Animal {
    public void sing() {
        System.out.println("鸟在唱歌!");
    }
}

class Fish extends Animal {
    public void swiming() {
        System.out.println("鱼在游泳!");
    }
}
