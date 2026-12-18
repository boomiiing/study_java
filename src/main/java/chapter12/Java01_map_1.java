package chapter12;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class Java01_map_1 {
    public static void main(String[] args) {
        HashMap map = new HashMap<>();
        map.put("zhangsan",1);
        map.put("lisi",2);
        map.put("wangwu",3);
        map.put("zhaoliu",4);
        System.out.println(map.keySet());
        map.remove("wangwu");
        System.out.println(map.keySet());
        Set<String> keys = map.keySet();
        System.out.println(keys);
        Iterator<String> iterator = keys.iterator();
        while(iterator.hasNext()){
            String current = iterator.next();
            if("zhaoliu".equals(current)){
                iterator.remove();
            }
            System.out.println(map.get(current));

        }
        System.out.println(map.keySet());
    }
}
