public class Calculator {
    public Calculator() {
        System.out.println("Calculator initialized");
    }
}
    public double add(double a, double b) { return a + b; }
    public double subtract(double a, double b) { return a - b; }
    public double multiply(double a, double b) { return a * b; }

    public double divide(double a, double b) {
        if (b == 0) throw new IllegalArgumentException("Division by zero is not allowed");
        return a / b;
    }
    public double power(double base, double exponent) { return Math.pow(base, exponent); }
    public double sqrt(double number) {
        if (number < 0) throw new IllegalArgumentException("Cannot calculate square root of negative number");
        return Math.sqrt(number);
    }
