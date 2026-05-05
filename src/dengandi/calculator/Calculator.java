package dengandi.calculator;

public class Calculator {

    private Operation operation;

    // Dependency Injection via constructor
    public Calculator(Operation operation) {
        this.operation = operation;
    }

    public int calculate(int a, int b) {
        return operation.execute(a, b);
    }
}
