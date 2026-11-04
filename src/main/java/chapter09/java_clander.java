package chapter09;

import java.util.Calendar;

public class java_clander {
    public static void main(String[] args) {
        System.out.println("星期一\t星期二\t星期三\t星期四\t星期五\t星期六\t星期日");
        Calendar firstDate = Calendar.getInstance();
        int max = firstDate.getMaximum(Calendar.DAY_OF_MONTH);
        for (int i = 1; i <= max;i++){
            int weekNow = firstDate.get(Calendar.DAY_OF_WEEK) - 1;

            if(i == 1){
                for (int j = 1; j<weekNow;j++){
                    System.out.print("\t\t");
                }
            }
            System.out.print( i + "\t\t");
            if(weekNow==0){
                System.out.print("\n");
            }
            firstDate.add(Calendar.DATE,1);
        }
    }
}
