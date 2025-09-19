package task1.bai2;

import java.util.Scanner;

public class app {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Bạn nhập giá trị nhiệt độ :");
        double nhietDo = sc.nextDouble();
        System.out.println("Bạn nhập đơn vị(C/F):");
        char donVi = Character.toUpperCase(sc.next().charAt(0));
        if (donVi == 'C') {
            double doF = nhietDo * 9 / 5 + 32;
            System.out.println("Nhiet do do F la: " + doF);
        } else if (donVi == 'F') {
            double doC = (nhietDo - 32) * 5 / 9;
            System.out.println("Nhiet do do C la: " + doC);
            
        }else{
            System.out.println("Đơn vị không hợp lệ! Vui lòng nhập C hoặc F.");
        }
        sc.close();
    }
}
