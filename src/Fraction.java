public class Fraction {
    int n, d;

    public Fraction(int n, int d) {
        this.n = n;
        this.d = d;
    }

    public Fraction addition(Fraction other) {
        return new Fraction(this.n * other.d + other.n * this.d, this.d * other.d);
    }

    public Fraction subtraction(Fraction other) {
        return new Fraction(this.n * other.d - other.n * this.d, this.d * other.d);
    }

    public Fraction multiplication(Fraction other) {
        return new Fraction(this.n * other.n, this.d * other.d);
    }

    public Fraction division(Fraction other) {
        return new Fraction(this.n * other.d, this.d * other.n);
    }

    public void print() {
        System.out.println("Result: " + n + "/" + d);
    }
}