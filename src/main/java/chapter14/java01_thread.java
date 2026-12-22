package chapter14;

public class java01_thread {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName());

        AThread thread = new AThread();
        thread.start();
    }
}

class AThread extends Thread{
    public void run() {
        System.out.println(Thread.currentThread().getName());
    }
}