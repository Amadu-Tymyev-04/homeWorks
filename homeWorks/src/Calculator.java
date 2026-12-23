public class Calculator {
    public double Calculate (double a, double b, String operation) {
        return switch (operation) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) {
                    throw new ArithmeticException("Деление на ноль запрещено!");
                }
                yield a / b;
            }
            default -> throw new IllegalArgumentException("Неизвестная операция: " + operation);
        };
    }
}
