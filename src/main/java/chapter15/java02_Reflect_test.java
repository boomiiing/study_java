package chapter15;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class java02_Reflect_test {
    public static void main(String[] args) throws Exception {
//        Emp emp = new Emp("admin","admin");
        Class empClass = Emp.class;
        Constructor declaredConstructor = empClass.getDeclaredConstructor();
        Object o = declaredConstructor.newInstance();
        Field account = empClass.getField("account");
        Field passWord = empClass.getField("passWord");
        account.set(o,"admin");
        passWord.set(o,"admin");
        Method login = empClass.getMethod("login");
        Object invoke = login.invoke(o);
        System.out.println(invoke);
    }
}

class Emp{
    public String account;
    public String passWord;
    public boolean login(){
        if("admin".equals(account)&&"admin".equals(passWord)){
            return true;
        }else{
            return false;
        }
    }
}
