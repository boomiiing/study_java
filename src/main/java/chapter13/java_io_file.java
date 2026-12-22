package chapter13;

import java.io.File;

public class java_io_file {
    public static void main(String[] args) {
        String path = "C:\\Users\\m\\IdeaProjects\\study_java\\data\\info.txt";
        File file = new File(path);
        System.out.println(file);
        System.out.println(file.isFile());
        System.out.println(file.isDirectory());
        System.out.println(file.exists());
        System.out.println(file.getName());
        System.out.println(file.lastModified());
        System.out.println(file.getAbsolutePath());
        System.out.println(file.length());
    }
}
