package chapter13;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class java_io_file_copy {
    public static void main(String[] args) {
        String srcPath = "C:\\Users\\m\\IdeaProjects\\study_java\\data\\info.txt";
        String tarPath = "C:\\Users\\m\\IdeaProjects\\study_java\\data\\info_copy.txt";

        FileInputStream inputStream = null;
        FileOutputStream outputStream = null;
        try {
            inputStream = new FileInputStream(srcPath);
            outputStream = new FileOutputStream(tarPath);
//            for (int i = 0;i<file.length();i++ ){
//                int data = inputStream.read();
//                outputStream.write(data);
//            }

            int data = -1;
            while((data=inputStream.read())!=-1){
                outputStream.write(data);
            }
        }catch (IOException e){
            throw new RuntimeException(e);
        }finally{
            if(inputStream!=null){
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            if(outputStream!=null){
                try {
                    outputStream.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }



    }
}
