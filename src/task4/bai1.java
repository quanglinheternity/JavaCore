package task4;

import java.util.ArrayList;
import java.util.Scanner;

public class bai1 {
    public static void main(String[] args) {
        ArrayList<String> listBook = new ArrayList<String>();
        listBook.add("thanh binh");
        listBook.add("chim xa xuong");
        Scanner sc = new Scanner(System.in);
        while (true) {
             System.out.println("Chọn phương thức 1(thêm) 2(sửa) 3(xóa) 4(tìm kiếm) 5(thoát)");
        int chon = sc.nextInt();
        sc.nextLine();
        
        switch (chon) {
            case 1:
                System.out.println("nhập tên sách: ");
                String tenSach = sc.nextLine();
                listBook.add(tenSach);
                break;
            case 2:
                System.out.println("Danh sách sách: " + listBook);
                System.out.println("nhập tên sách muốn sửa: ");
                String tenSach1 = sc.nextLine();
                System.out.println("nhập tên sách mới: ");
                String tenSach2 = sc.nextLine();
                listBook.set(listBook.indexOf(tenSach1), tenSach2);
                break;
            case 3:
                System.out.println("Danh sách sách: " + listBook);
                System.out.println("nhập tên sách muốn xóa: ");
                String tenSach3 = sc.nextLine();
                listBook.remove(tenSach3);
                break;
            case 4:
                System.out.println("Danh sách sách: " + listBook);
                System.out.println("nhập tên sách muốn tìm kiếm: ");
                String tenSach4 = sc.nextLine();
                for(int i = 0 ; i < listBook.size(); i++){
                    if(listBook.get(i).contains(tenSach4)){
                        System.out.println("Tim thay: " + listBook.get(i));
                    }
                }
                break;
            case 5:
                System.out.println("Thoát chương trình.");
                    sc.close();
                    return;
            default:
                System.out.println("Lựa chọn không hợp lệ!");
        }
        }
       
    }
}
