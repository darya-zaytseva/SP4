import java.util.Scanner;
public class Main {
    public static int Max(int money, int price, int wrap) {
        int chocolates = money / price;
        int wrappers = chocolates;
        while (wrappers >= wrap) {
            int newChocolates = wrappers / wrap;
            chocolates += newChocolates;
            wrappers = wrappers % wrap + newChocolates;
        }
        return chocolates;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Шоколадки ===");
        System.out.print("Введите количество денег ($): ");
        int money = scanner.nextInt();
        System.out.print("Введите цену одной шоколадки ($): ");
        int price = scanner.nextInt();
        System.out.print("Введите количество оберток для обмена на шоколадку: ");
        int wrap = scanner.nextInt();
        if (money < 1 || price < 1 || wrap < 1) {
            System.out.println("Ошибка: все значения должны быть больше 0!");
            return;
        }
        if (money < price) {
            System.out.println("Недостаточно денег для покупки даже одной шоколадки!");
            return;
        }
        int result = Max(money, price, wrap);
        System.out.println("\n=== Результат ===");
        System.out.println("При деньгах: $" + money);
        System.out.println("Цене шоколадки: $" + price);
        System.out.println("Обмене " + wrap + " оберток на 1 шоколадку");
        System.out.println("Максимальное количество шоколадок: " + result);
        Calc(money, price, wrap, result);
        scanner.close();
    }
    public static void Calc(int money, int price, int wrap, int total) {
        System.out.println("\n=== Расчёт ===");
        int chocolates = money / price;
        int a = chocolates;
        int totalChocolates = chocolates;
        System.out.println("1. Покупаем " + chocolates + " шоколадок за $" + money);
        System.out.println("Получаем " + a + " оберток");
        System.out.println("Всего шоколадок: " + totalChocolates);
        int step = 2;
        boolean exchanged = false;
        while (a >= wrap) {
            int c = a / wrap;
            int b = a % wrap;
            System.out.println(step + ". Обмениваем " + a + " оберток на " + c + " шоколадок");
            totalChocolates += c;
            a = b + c;
            System.out.println("Осталось оберток: " + b + " + " + c + " = " + a);
            System.out.println("Всего шоколадок: " + totalChocolates);
            step++;
            exchanged = true;
        }
        if (!exchanged) {
            System.out.println("Нельзя обменять обертки (нужно " + wrap + ", а есть " + a + ")");
        }
        System.out.println("\nИтог: " + total + " шоколадок");
    }
}