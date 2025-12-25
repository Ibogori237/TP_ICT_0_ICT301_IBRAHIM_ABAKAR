package OCP;

class Calculator {
    public double calculate(String type, double a, double b) {
        if (type.equals("add")) return a + b;
        if (type.equals("sub")) return a - b;
        return 0;
    }
}
