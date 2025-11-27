public class ThreadTest03 {
    /**
     * 线程的生命周期
     * 1.新建状态
     * 2.就绪状态
     * 3.运行状态
     * 4.阻塞状态
     * 5.死亡状态
     */
    public static void main(String[] args) {
        // 采用匿名内部类方式
        Thread thread = new Thread(new MyRunnable() {
            @Override
            public void run() {
                for(int i = 0; i < 100; i++) {
                    System.out.println("分支线程----> " + i);
                }
            }
        });

        thread.start();

        for(int i = 0; i < 100; i++) {
            System.out.println("主线程---> " + i);
        }
    }
}
