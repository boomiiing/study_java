package chapter10;

public class java_exception3 {
    public static void main(String[] args){
        //格式化异常
        String s = "a123";
//        Integer A  = Integer.parseInt(s);
//        System.out.println(A);
        //类型转换异常
        Object o1 = new Obj1();
        Obj2 o2 = (Obj2)o1;
    }
}

class Obj1{

}

class Obj2{

}
