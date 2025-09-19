package task4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class bai2 {
    public static void main(String[] args) {
        HashMap<String, ArrayList<String>> TTkhach = new HashMap<String, ArrayList<String>>();
        Scanner sc = new Scanner(System.in);
        ArrayList<String> kh1 = new ArrayList<>();
        kh1.add("Nguyễn Quang Linh"); 
        kh1.add("Hà Nội");            
        kh1.add("0123456789");        

        TTkhach.put("PH56112", kh1);

        ArrayList<String> kh2 = new ArrayList<>();
        kh2.add("Nguyễn Huy Minh");
        kh2.add("HCM");
        kh2.add("0987654321");

        TTkhach.put("PH56113", kh2);

        ArrayList<String> kh3 = new ArrayList<>();
        kh2.add("Nguyễn ngọc Lan");
        kh2.add("Hải Phòng");
        kh2.add("1234567890");

        TTkhach.put("PH56321", kh3);

        System.out.print("Nhập mã khách hàng cần tìm: ");
        String searchMa = sc.nextLine();
        sc.close();
        ArrayList<String> c = TTkhach.get(searchMa);
        if (c != null) {
            System.out.println("Mã khách hàng: " + searchMa);
            System.out.println("Tên khách hàng: " + c.get(0));
            System.out.println("Diện tích: " + c.get(1));
            System.out.println("Số diện thoại: " + c.get(2));
            
        }
        else {
            System.out.println("Không tìm thấy khách hàng");
        }
    }
}
