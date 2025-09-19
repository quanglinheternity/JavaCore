package task6.bai2;

public class Fraction {
    private int tuSo , mauSo;

    public Fraction(int tuSo, int mauSo) {
        if(mauSo == 0) throw new IllegalArgumentException("Mau so khong hop le");

        this.tuSo = tuSo;
        this.mauSo = mauSo;
        rutGon();
    }
    public Fraction add(Fraction other) {
        int tuSoMoi = tuSo * other.mauSo + mauSo * other.tuSo;
        int mauSoMoi = mauSo * other.mauSo;
        return new Fraction(tuSoMoi, mauSoMoi);
    }
    public Fraction subtract(Fraction other) {
        int tuSoMoi = tuSo * other.mauSo - mauSo * other.tuSo;
        int mauSoMoi = mauSo * other.mauSo;
        return new Fraction(tuSoMoi, mauSoMoi);
    }
    public Fraction multiply(Fraction other) {
        int tuSoMoi = tuSo * other.tuSo;
        int mauSoMoi = mauSo * other.mauSo;
        return new Fraction(tuSoMoi, mauSoMoi);
    }
    public Fraction divide(Fraction other) {
        if (other.tuSo == 0) {
            throw new IllegalArgumentException("Khong the chia cho 0");
        }
        int tuSoMoi = tuSo * other.mauSo;
        int mauSoMoi = mauSo * other.tuSo;
        return new Fraction(tuSoMoi, mauSoMoi);
    }
    public void rutGon() {
        int ucln = ucln(Math.abs(tuSo), Math.abs(mauSo));
        tuSo /= ucln;
        mauSo /= ucln;
        if (mauSo < 0) {
            tuSo *= -1;
            mauSo *= -1;
        }
    }
    public int ucln(int a, int b) {
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }
    public String toString() {
        return tuSo + "/" + mauSo;
    }

}
