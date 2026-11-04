package chapter11;

import java.util.ArrayList;

public class java_collection01 {
    public static void main(String[] args) {
        ArrayList arrayList  = new ArrayList(2);
        arrayList.add("a");
        arrayList.add("b");
        arrayList.add("c");
        arrayList.add("d");
        System.out.println(arrayList);
        System.out.println(arrayList.size());
        System.out.println(arrayList.get(2));
        System.out.println(arrayList.set(2, "e"));
        System.out.println(arrayList);
        System.out.println(arrayList.remove(2));
        System.out.println(arrayList);


    }
}
