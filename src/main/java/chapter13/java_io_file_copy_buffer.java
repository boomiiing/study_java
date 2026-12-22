package chapter13;

import java.io.*;

public class java_io_file_copy_buffer {
    public static void main(String[] args) {
        String srcPath = "C:\\Users\\m\\IdeaProjects\\study_java\\data\\info.txt";
        String tarPath = "C:\\Users\\m\\IdeaProjects\\study_java\\data\\info_copy.txt";

        FileInputStream inputStream = null;
        FileOutputStream outputStream = null;
        BufferedInputStream bufferedInputStream = null;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            inputStream = new FileInputStream(srcPath);
            outputStream = new FileOutputStream(tarPath);
            bufferedInputStream = new BufferedInputStream(inputStream);
            bufferedOutputStream = new BufferedOutputStream(outputStream);
            byte[] info = new byte[1024];


            int data = -1;
            while((data=bufferedInputStream.read(info))!=-1){
                outputStream.write(info,0,data);
            }
        }catch (IOException e){
            throw new RuntimeException(e);
        }finally{
            if(bufferedInputStream!=null){
                try {
                    bufferedInputStream.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            if(bufferedOutputStream!=null){
                try {
                    bufferedOutputStream.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }



    }
}


