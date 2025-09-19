package task7.bai1;

public class PartTimeEmployee extends Employee {
    public PartTimeEmployee(String name, int age, String address) {
        super(name, age, address);
    }
    @Override
    public double tinhLuong(int soGiolamViec) {
        int luong = 25 * soGiolamViec;
        return luong;
    }
}
