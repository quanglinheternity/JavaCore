package task2;

import java.util.Scanner;

public class bai3 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("bạn nhập số thứ 1:");
        int so1 = sc.nextInt();
        sc.nextLine();
        
        System.out.println("bạn nhập phép tính (+ - / *) :");
        String pheTinh = sc.nextLine();

        System.out.println("bạn nhập số thứ 2:");
        int so2 = sc.nextInt();
        sc.nextLine();
        sc.close();
        float kq = 0;
        switch (pheTinh) {
            case "+":
                kq = so1 + so2;
                break;
            case "/":
                if (so2 !=0) {
                    kq = (float) so1 / so2;
                }else{
                    System.out.println("ko thể chia đc cho ko");
                }
                break;
            case "-":
                kq = so1 - so2;
                break;
            case "*":
                kq = so1 * so2;
                break;
        
            default:
                System.out.println("Bạn nhập sai");
                break;
        }
        System.out.println("kết quả là:" + kq);
        
    }
}
