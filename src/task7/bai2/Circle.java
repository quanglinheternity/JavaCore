package task7.bai2;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Circle extends Shape {
    private double r;
    public Circle(double r) {
        this.r= r;
    }
    public double calculateArea() {
        BigDecimal bigDecimal = new BigDecimal(r * r * Math.PI);

        return bigDecimal.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
