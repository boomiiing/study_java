package chapter15;

public class java01_Reflect {
    public static void main(String[] args) {
        Human human = new User();
        human.test1();
//        human.test2();
        Class<? extends Human> aClass = human.getClass();
        System.out.println(aClass.getName());
        System.out.println(aClass.getSimpleName());
        System.out.println(aClass.getPackageName());
        System.out.println(aClass.getSuperclass());
    }
}

class Human{
    public void test1(){
        System.out.println("这是人！");
    }
}

class User extends Human{
    public void test2(){
        System.out.println("这是用户！");
    }
}