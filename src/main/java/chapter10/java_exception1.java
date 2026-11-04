package chapter10;

public class java_exception1 {
    public static void main(String[] args) {
        class User{
             String name ="";
        };
        User user = null;
        try{
            System.out.println(user.name);
        }catch(NullPointerException err){
            System.out.println("aaaaaaaaaaaaa"+err);
        }
    }
}
