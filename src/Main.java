import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Введите первое число: ");
        int num1 = scan.nextInt();

        System.out.println("Введите второе число: ");
        int num2 = scan.nextInt();

        int res1 = num1 + num2;
        int res2 = num1 - num2;
        int res3 = num1 * num2;
        int res4 = num1 / num2;

        System.out.println("Результат: " );
        System.out.println("Сложение: " + res1 + "\n" + "Вычитание: " + res2 + "\n"
        + "Умножение: " + res3 + "\n" + "Деление: " + res4
        );
    }
}