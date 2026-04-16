import java.util.*;

public class Main {
    public static void main(String[] args) {

        //*********Задание 1*********
        Scanner scanner = new Scanner(System.in);
        int a, b;

        while (true) {
            System.out.print("Введите число a: ");
            try {
                a = scanner.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: Вы ввели не число! Попробуйте снова.");
                scanner.next();
            }
        }

        while (true) {
            System.out.print("Введите число b: ");
            try {
                b = scanner.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: Вы ввели не число! Попробуйте снова.");
                scanner.next();
            }
        }

        //Сравнение чисел
        comparisonTwoNumbers(a, b);

        //Калькулятор
        sum(a, b);
        subtraction(a, b);
        multiplication(a, b);
        division(a, b, scanner);

        //*********Задание 2*********
        Scanner scanner2 = new Scanner(System.in);

        System.out.print("Введите строку str1: ");
        String str1 = scanner2.nextLine();

        System.out.print("Введите строку str2: ");
        String str2 = scanner2.nextLine();

        comparisonString(str1, str2);

        //*********Задание 3*********
        int[] array = {1, 0, -3, 54, 99, 100, -666, -8};
        printEvenNumbers(array);

    }

    static void comparisonTwoNumbers(int a, int b) {
        if (a > b) {
            System.out.println("a > b");
        }
        if (a < b) {
            System.out.println("a < b");
        }
        if (a == b) {
            System.out.println("a = b");
        }
    }

    static void sum(int a, int b) {
        System.out.println(a + b);
    }

    static void subtraction(int a, int b) {
        System.out.println(a - b);
    }

    static void multiplication(int a, int b) {
        System.out.println(a * b);
    }

    static void division(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("На ноль делить нельзя");
        } else {
            double c = (double) a / b;
            System.out.println(c);
        }
    }

    static void division(int a, int b, Scanner scanner) {
        try {
            division(a, b);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            while (true) {
                System.out.print("Введите другое b: ");
                try {
                    b = scanner.nextInt();
                    break;
                } catch (InputMismatchException err) {
                    System.out.println("Ошибка: Вы ввели не число! Попробуйте снова.");
                    scanner.next();
                }
            }
            division(a, b, scanner);
        }
    }

    static void comparisonString(String a, String b) {
        if (a.equals(b)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }
    }

    static void printEvenNumbers(int[] array) {
        for (int num : array) {
            if (num % 2 == 0) {
                System.out.printf("%d ", num);
            }
        }
    }
}
