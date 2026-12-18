package chapter12;

import java.lang.reflect.Array;
import java.util.Arrays;

public class java02_map_2 {
    public static void main(String[] args) {
        int[] arr = {5,2,4,3,1};
        int[] arr1 = {1,2,3,4,5};
        int[] arr2 = {5,2,3,4,1};
        System.out.println(arr);
        System.out.println(Arrays.toString(arr));
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.binarySearch(arr, 4));
        System.out.println(Arrays.equals(arr, arr1));
        System.out.println(Arrays.equals(arr1, arr2));
    }
}
