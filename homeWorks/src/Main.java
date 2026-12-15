import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Задание 1: Найти первое число от 10, которое делится на 7, пропуская чётные.
        for (int i = 10; ; i++) {
            if (i % 2 == 0) {
            } else {
                if (i % 7 == 0) {
                    System.out.println("Решения на 1 задание: ");
                    System.out.println("Первое число от 10, которое делится на 7 равняется - " + i);
                    break;
                }
            }
        }

        /* Задание 2: напиши программу, которая:
        Заполняет массив из 10 случайных чисел от 1 до 100.
        Выводит массив.
        Находит сумму, среднее, максимум, минимум.
        Считает количество чётных и нечётных.
        Разворачивает массив и выводит его.
        Сортирует и выводит отсортированный массив.
         */
        int[] numbers = new int[10];
        Random random = new Random();

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(100) + 1;
        }
        System.out.println("\n" + "Решения на 2 задание:");
        System.out.println("Массив: " + Arrays.toString(numbers));

        int sum = 0;
        int max = numbers[0];
        int min = numbers[0];
        int chenCount = 0;
        int neChetCount = 0;

        for (int num : numbers) {
            sum += num;
            if (num > max) {
                max = num;
            }
            if (num < min) {
                min = num;
            }
            if (num % 2 == 0) {
                chenCount++;
            } else {
                neChetCount++;
            }
        }
        double average = (double) sum / numbers.length;

        System.out.println("Сумма: " + sum);
        System.out.println("Максимальное число: " + max);
        System.out.println("Минимальное число: " + min);
        System.out.println("Количество четных чисел: " + chenCount);
        System.out.println("Количество нечетных чисел: " + neChetCount);
        System.out.println("Среднее: " + average);

        for (int i = 0; i < numbers.length / 2; i++) {
            int temp = numbers[i];
            numbers[i] = numbers[numbers.length - 1 - i];
            numbers[numbers.length - 1 - i] = temp;
        }
        System.out.println("Развернутый массив: " + Arrays.toString(numbers));

        Arrays.sort(numbers);
        System.out.println("Отсортированный массив: " + Arrays.toString(numbers));
    }
}