import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@SuppressWarnings("all")
public class Main {
    public static void main(String[] args) {
        // for(int i: new int[]{1,2}) {
        //     System.out.println(i);
        // }
        List list = new ArrayList();
        list.add(new Book("曹梦芹", "《红楼梦》", 101.89));
        list.add(new Book("施耐庵", "《水浒传》", 111.89));
        list.add(new Book("罗贯中", "《三国演义》", 131.89));
        list.add(new Book("吴承恩", "《西游记》", 121.89));
        for(Object obj: list) {
            System.out.println(obj);
        }
        Iterator iterator = list.iterator();
        while(iterator.hasNext()) {
            Object obj = iterator.next();
            System.out.println(obj);
        }

        for(int i = 0; i < list.size(); i++) {
            for(int j = 0; j < list.size() - 1 -i; j++) {
                
            }
        }
    }
}

class Book {
    private String name;
    private String author;
    private double price;

    @Override
    public String toString() {
        return "作者:" + author + "\t," + "书籍:" + name + "\t," + "价格:" + price;
    }

    public Book(String name, String author, double price) {
        this.name = name;
        this.author = author;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}