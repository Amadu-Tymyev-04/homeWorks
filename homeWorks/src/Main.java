import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       Calculator calculator = new Calculator();

       while (true) {
           try {
               System.out.print("Введите первое число или введите (exit) для выхода: ");
               if (scanner.hasNext("exit")) {
                   break;
               }
               double a = scanner.nextDouble();

               System.out.print("Введите операцию (+, -, *, /): ");
               String operation = scanner.next();

               System.out.print("Введите второе число: ");
               double b = scanner.nextDouble();

               double result = calculator.Calculate(a, b, operation);
               System.out.println("Результат операции: " + result);
           } catch (ArithmeticException | IllegalArgumentException e) {
               System.out.println("Ошибка вычисления: " + e.getMessage());
           } catch (InputMismatchException e) {
               System.out.println("Ошибка ввода. Введите число!");
               scanner.nextLine();
           }
       }
    }
}