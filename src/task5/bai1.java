package task5;

import java.io.FileWriter;
import java.util.Scanner;

public class bai1 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            FileWriter fw = new FileWriter("Sach.txt");

            System.out.println("nhập số sách:");
            int soSach = sc.nextInt();
            sc.nextLine();
            for (int i = 0; i < soSach; i++) {
                System.out.println("nhập tên sách " + (i + 1) + ":");
                String tenSach = sc.nextLine();
                fw.write(tenSach + "\n");
            }
            fw.close();
            System.out.println("đã lưu file");
        } catch (Exception e) {
            e.printStackTrace();
        }
        

    }
}
