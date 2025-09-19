package task3;

import java.util.Scanner;

public class bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhận số phần tử mảng chỗi:");
        int n = sc.nextInt();
        sc.nextLine();
        String[] mang = new String[n];
        
        for (int i = 0; i < n ; i++) {
            System.out.println("nhập phần tử " +  (i+1) +" :");
            mang[i]=sc.nextLine();
        }
    //    System.out.println(Arrays.toString(mang));
        System.out.println("nhập kí tự cần đếm:");
        String kyTu = sc.nextLine().charAt(0) + "";
        sc.close();
        int dem = 0;
        for (int i = 0; i < n; i++) {
            for(int j = 0 ; j < mang[i].length() ; j++) {
                if (mang[i].charAt(j) == kyTu.charAt(0)) {
                    dem++;
                }
            }
        }
        System.out.println("ký tự " + kyTu + " xuat hien " + dem + " lan");

    }
}
