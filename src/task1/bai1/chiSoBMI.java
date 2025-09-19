package task1.bai1;

import java.util.Scanner;

public class chiSoBMI {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhập cân nặng (kg): ");
        double canNang = sc.nextDouble();
        System.out.println("Nhập chiều cao (m): ");
        double chieuCao = sc.nextDouble();
        sc.close();
        double bmi = canNang / (chieuCao * chieuCao);

        if (bmi < 18.5) {
            System.out.println("Gầy");
        } else if (bmi < 25) {
            System.out.println("bình thường");
        } else if (bmi < 30) {
            System.out.println("thừa cân");
        } else {
            System.out.println("béo phì");
        }
        
    }
}