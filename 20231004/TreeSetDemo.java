import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
        Customer c1 = new Customer(30);
        Customer c2 = new Customer(32);
        Customer c3 = new Customer(29);
        Customer c4 = new Customer(20);
        Customer c5 = new Customer(15);
        TreeSet<Customer> treeMap = new TreeSet();
        treeMap.add(c1);
        treeMap.add(c2);
        treeMap.add(c3);
        treeMap.add(c4);
        treeMap.add(c5);
        for(Customer customer : treeMap) {
            System.out.println(customer);
        }

    }
}

class Customer implements Comparable<Customer> {
    int age;

    public Customer(int age) {
        this.age = age;
    }

    @Override
    public int compareTo(Customer o) {
        return o.age - this.age;
    }

    @Override
    public String toString() {
        return "Customer: [age]" + this.age;
    }
}
