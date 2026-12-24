package chapter14;

public class java05_thread_sync {
    public static void main(String[] args) {
        Num num = new Num();
        User user = new User(num);
        user.start();
        Bank bank = new Bank(num);
        bank.start();
    }
}

class Num {
    boolean flag = false;
};

class User extends Thread{
    private Num num;
    public User(Num num){
        this.num = num;
    }
    public void run(){
        synchronized (num){
            System.out.println("我是第一个到的，但是银行没有开门！");
            while(!num.flag){
                try {
                    num.wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            System.out.println("银行开门了，我开始办理业务了！");
        }
    }
}

class Bank extends Thread{
    private Num num;
    public Bank(Num num){
        this.num = num;
    }
    public void run(){
        synchronized (num){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("银行上班了！");
            num.flag = true;
            num.notifyAll();
        }
    }
}