package chapter13;

import java.io.*;

public class java_io_file_object {
    public static void main(String[] args) {
        String objPath = "C:\\Users\\m\\IdeaProjects\\study_java\\data\\objFile.txt";
        File file = new File(objPath);
        ObjectOutputStream objectOutputStream = null;
        FileOutputStream fileOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(file);
            objectOutputStream = new ObjectOutputStream(fileOutputStream);
            User user = new User("liming");
            objectOutputStream.writeObject(user);
            objectOutputStream.flush();
        }catch (IOException e){
            throw new RuntimeException(e);
        }finally{
            if(objectOutputStream!=null){
                try {
                    objectOutputStream.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }



    }
}
 class User implements Serializable{
    String name;
    User(String name){
        this.name = name;
    }
    public void getName(){
        System.out.println(this.name);
    }
}
