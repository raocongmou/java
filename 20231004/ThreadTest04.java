public class ThreadTest04 {
    public static void main(String[] args) {
        String mainName = Thread.currentThread().getName();
        System.out.println(mainName);
        MyThread2 myThread = new MyThread2();
        myThread.setName("分支线程1");
        myThread.start();
    }
}

class MyThread2 extends Thread {
    @Override
    public void run() {
        String threadName = this.currentThread().getName();
        for(int i = 0; i < 100; i++) {
            System.out.println(threadName + "--->" + i);
        }
    }
}