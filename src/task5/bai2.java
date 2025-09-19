package task5;

import java.util.Scanner;

public class bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try  {
            System.out.println("nhập số Nguyên:");
            int soNguyen = sc.nextInt();
            System.out.println("Số nguyên nhập: " + soNguyen);
            break;
            
        } catch (Exception e) {
            // e.printStackTrace();
            System.out.println("Số ko hợp lệ. Vui lọc nhập lại.");
            sc.next();
        }
        }
        sc.close();
        
    }
}
