import java.time.Year;

public class Lesson14 {
    public static void main(String[] args) {
        //Задача 1: Проверить, является ли число чётным, int number = 7;
        int number = 7;
        if (number % 2 == 0) {
            System.out.println("Число " + number + " - четное");
        } else {
            System.out.println("Число " + number + " - не четное");
        }

        //Задача 2: Найти максимум из двух чисел, int a = 15, b = 23;
        int[] arr = new int[]{15, 23};
        int max = arr[0];
        for(int num : arr) {
            if (max < num) {
                max = num;
            }
        }
        System.out.println("Максимальное число - " + max);

        //Задача 3: Оределить знак числа, int number = -5;
        int numbers = -5;
        if (numbers > 0) {
            System.out.println("Число положительно");
        } else if (numbers < 0) {
            System.out.println("Число отрицательное");
        } else {
            System.out.println("Число равно 0");
        }

        //Задача 4: Вывести високосный год или нет, int year = 2024;
        int year = 2024;
        if (Year.isLeap((long)year)) {
            System.out.println(year + " - високосный год");
        } else {
            System.out.println(year + " - не високосный год");
        }
    }
}