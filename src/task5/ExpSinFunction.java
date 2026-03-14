package task5;

public class ExpSinFunction implements Evaluatable {

    private double a;

    public ExpSinFunction(double a) {
        this.a = a;
    }

    @Override
    public double evalf(double x) {
        return Math.exp(-Math.abs(a) * x) * Math.sin(x);
    }

    @Override
    public String toString() {
        return "exp(-|a|*x)*sin(x)";
    }
}