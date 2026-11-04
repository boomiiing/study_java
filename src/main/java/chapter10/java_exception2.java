package chapter10;

public class java_exception2 {
    public static void main(String[] args) {
        //索引越界
        String[] arr = new String[3];

        arr[0]="zhangsan";
        arr[1]="lisi";
        arr[2]="wangwu";
//        arr[3]="zhaoliu";

        //字符串索引越界

        String str = "asd";
        System.out.println(str.charAt(1));
//        System.out.println(str.charAt(3));
        System.out.println(str.substring(1));
    }
}
