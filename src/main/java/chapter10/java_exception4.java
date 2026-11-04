package chapter10;

public class java_exception4 {
    public static void main(String[] args){
        String passName = "";
        String passWord = "";
       Login login = new Login(passName,passWord);
    }
}

class Login{
        public Login(String passName,String passWord){
            if(passName!="admin"){
                System.out.println("账号错误！");
            }
            if(passWord!="admin"){
                System.out.println("密码错误！");
            }
        }
}

class LogInException extends RuntimeException{
    public LogInException(){

    }
}