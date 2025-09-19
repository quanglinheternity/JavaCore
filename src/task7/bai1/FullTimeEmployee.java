package task7.bai1;

public class FullTimeEmployee extends Employee{
    private double salaryCB;
    public FullTimeEmployee(String name, int age, String address, double salaryCB) {
        super(name, age, address);
        this.salaryCB = 15000;
    }

    @Override
    public double tinhLuong(int soGiolamViec) {
        double soCong = (double) soGiolamViec/8;
        // System.out.println(soCong);
        double luong1ngay = (double) this.salaryCB/26;
        double luong = (double) luong1ngay * soCong;
        return Math.round(luong);
    }
}
