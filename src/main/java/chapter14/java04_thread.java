package chapter14;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class java04_thread {
    public static void main(String[] args) {
        //Todo 线程池；
        //1.创建固定数量的线程数量
//      ExecutorService executorService = Executors.newFixedThreadPool(3);
        //2.根据需求动态创建线程
//        ExecutorService executorService = Executors.newCachedThreadPool();
        //3.单一线程
//        ExecutorService executorService = Executors.newSingleThreadExecutor();
        //4.定时调度线程
        ExecutorService executorService = Executors.newScheduledThreadPool(3);
        for (int i = 0;i<20;i++){
            executorService.submit(new Runnable() {
                @Override
                public void run() {
                    System.out.println(Thread.currentThread().getName());
                }
            });
        }

    }
}
