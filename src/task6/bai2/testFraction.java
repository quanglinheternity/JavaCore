package task6.bai2;

public class testFraction {
    public static void main(String[] args) {
        Fraction f1 = new Fraction(1, 99);
        Fraction f2 = new Fraction(3, 4);
        Fraction f3 = f1.add(f2);
        Fraction f4 = f1.multiply(f2);
        Fraction f5 = f1.divide(f2);
        Fraction f6 = f1.subtract(f2);
        
        System.out.println(f3);
        System.out.println(f4);
        System.out.println(f5);
        System.out.println(f6);
    }
}
