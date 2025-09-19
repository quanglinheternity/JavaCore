package task2;

public class bai1 {
    public static void main(String[] args) {
        for(int i= 1 ; i <= 9 ; i++) {
            System.out.println("Bảng cửu chương " + i);
            for(int j = 1 ; j <= 10 ; j++) {
                // System.out.print("*");
                System.out.println(i +" x " + j + "=" + j * i );
            }
        }
    }
}
