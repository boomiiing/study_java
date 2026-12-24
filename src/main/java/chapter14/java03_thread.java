package chapter14;

public class java03_thread {
    public static void main(String[] args) {
//        MyThread t1 = new MyThread("第一个");
//        MyThread t2 = new MyThread("第二个");
//        t1.start();
//        t2.start();
        Thread t3 = new Thread(()->{
            System.out.println( "第三个线程！");
        });
        Thread t4 = new Thread(()->{
            System.out.println( "第四个线程！");
        });
        Thread t5 = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println( "第五个线程！");
            }
        });
        t3.start();
        t4.start();
        t5.start();
        System.out.println(Thread.currentThread().getName());
    }
}
class MyThread extends Thread {
    private String name;
    public MyThread(String name ){
        this.name = name;
    }
    public void run(){
        System.out.println(this.name + "线程！");
    }
}