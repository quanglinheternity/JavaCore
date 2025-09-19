package task2;

import java.util.Scanner;

public class bai2 {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("bạn hãy nhập 1 số nguyên:");
        int so = sc.nextInt();
        sc.close();
        boolean laSoNguyenTo = true;
        if (so < 2) {
            laSoNguyenTo = false;
        }
        else{
            for(int i = 2 ; i < so ; i++){
                if (so % i == 0) {
                    laSoNguyenTo = false;
                    break;
                }
            }
        }
        if (laSoNguyenTo) {
            System.out.println(so +" Là số nguyên tố");
        }else{
            System.out.println(so +" Là số không nguyên tố");
        }
        
        

    }
}
