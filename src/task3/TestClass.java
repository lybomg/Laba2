package task3;

public class TestClass {

    double a = 1.0;

    public double func(double x) {
        return Math.exp(-Math.abs(a) * x) * Math.sin(x);
    }

    public double func(double x, int n) {
        return Math.exp(-Math.abs(a) * x) * Math.sin(x);
    }

    @Override
    public String toString() {
        return "TestClass [a=" + a + ", exp(-abs(a)*x)*sin(x)]";
    }

}