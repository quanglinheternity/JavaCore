package task7.bai1;

public class testLuongNV {
    public static void main(String[] args) {
        PartTimeEmployee partTimeEmployee = new PartTimeEmployee("Nguyen Van B", 20, "Ha Noi");
        System.out.println(partTimeEmployee.tinhLuong(204));

        FullTimeEmployee fullTimeEmployee = new FullTimeEmployee("Nguyen Van C", 20, "Ha Noi", 20000);
        System.out.println(fullTimeEmployee.tinhLuong(204));
    }
}
