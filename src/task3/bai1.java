package task3;

import java.util.Arrays;

public class bai1 {
    public static void main(String[] args) {
        int [] arry = new int[]{2,9,8,2,4,6,24,7,32,7};

        for(int i = 0 ; i < arry.length -1;i++){
            for(int j = 0 ; j < arry.length - 1 - i ; j++){
                if (arry[j] > arry[j + 1]) {
                    int so = arry[j];
                    arry[j] = arry [j + 1];
                    arry[j + 1] = so;
                }
            }
        }
        System.out.println(Arrays.toString(arry));

    }
}
