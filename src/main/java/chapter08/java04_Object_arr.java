package chapter08;

public class java04_Object_arr {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,6,7};
        int start = 0;
        int last = nums.length - 1;
        int target = 6;
        int targetIndex = 0;
        while(start<=last){
             targetIndex = (start + last)/2;
            if(nums[targetIndex] < target){
                start = targetIndex;
            }else if(nums[targetIndex] > target){
                last = targetIndex;
            }else{
                break;
            }
        }

        System.out.println("目标位置："+targetIndex);

    }
}
