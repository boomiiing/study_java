package chapter11;

import java.util.LinkedList;

public class java01_linkedList {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.add("zhangsan");
        list.add("lisi");
        list.add("wangwu");
        System.out.println(list.getFirst());
        System.out.println(list.getLast());
        System.out.println(list);
        System.out.println(list.size());
        list.remove(2);
        System.out.println(list);
        LinkedList list2 = new LinkedList();
        list2.add("zhangsan1");
        list2.add("lisi12");
        list2.add("wangwu3");
        System.out.println(list2);
        list.addAll(list2);
        System.out.println(list);
    }
}
