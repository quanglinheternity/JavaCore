package task7.bai1;

public abstract class Employee {
    protected String name;
    protected int age;
    protected String address;
    protected double salary = 10000;
    public Employee(String name, int age, String address) {
        this.name = name;
        this.age = 0;
        this.address = "";
    }
    public abstract double tinhLuong(int soGiolamViec);
}
