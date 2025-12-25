package OCP;

interface Operation {
    double calculate(double a, double b);
}

class Addition implements Operation {
    public double calculate(double a, double b) {
        return a + b;
    }
}

class Subtraction implements Operation {
    public double calculate(double a, double b) {
        return a - b;
    }
}
