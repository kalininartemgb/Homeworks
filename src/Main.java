import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Task 1
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
        //Task 2
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }

        //Task 3
        for (int i = 0; i <= 17; i += 2) {
            System.out.println(i);
        }
        //Task 4
        for (int i = 10; i >= -10; i--) {
            System.out.println(i);
        }
        //TASK 5
        for (int i = 1904; i <= 2096; i += 4) {
            System.out.println(i + " год является високосным");
        }
        //TASK 6
        for (int i = 7; i <= 98; i += 7) {
            System.out.println(i);
        }
        //TASK 7
        int total = 1;
        for (int i = 0; i < 10; i++) {
            System.out.println(total);
            total *= 2;
        }
        //TASK 8
        int cashSavings = 29000;
        int jar = 0;
        for (int i = 1; i <= 12; i++) {
            jar = jar + cashSavings;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + jar + " рублей");
        }

        //TASK 9
        int cashSavingsInTheBank = 29000;
        int bank = 0;
        for (int i = 1; i <= 12; i++) {
            bank = bank + cashSavingsInTheBank;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + bank + " рублей");
            cashSavingsInTheBank = cashSavingsInTheBank + (cashSavingsInTheBank / 100);
        }

        //TASK 10
        int count = 2;
        int result;
        for (int i = 1; i <= 10; i++) {
            result = count * i;
            System.out.println(count + "*" + i + "=" + result);
        }
    }
}