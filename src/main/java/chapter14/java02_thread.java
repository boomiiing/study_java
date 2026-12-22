package chapter14;

public class java02_thread {
    public static void main(String[] args) throws Exception {

        AThread1 thread1 = new AThread1();
        AThread2 thread2 = new AThread2();
        thread2.start();
        thread1.start();
        thread2.join();
        thread1.join();
        System.out.println(Thread.currentThread().getName());

    }
}

class AThread1 extends Thread{
    public void run() {
        System.out.println("1"+Thread.currentThread().getName());
    }
}

class AThread2 extends Thread{
    public void run() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("2"+Thread.currentThread().getName());
    }
}