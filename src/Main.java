public class Main {
    public static void main(String[] args) {
        //task 1
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
        //task 2
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
        //task 3
        for (int i = 0; i <= 17; i += 2) {
            System.out.println(i);
        }
        //task 4
        for (int i = 10; i >= -10; i--) {
            System.out.println(i);
        }
        //task 5
        for (int i = 1904; i <= 2096; i += 4) {
            System.out.println(i + " год является високосным");
        }
        //task 6
        for (int i = 7; i <= 98; i += 7) {
            System.out.println(i);
        }
        //task 7
        for (int i = 1; i <= 512; i *= 2) {
            System.out.println(i);
        }
        //task 8
        int money = 29000;
        int total = 0;
        for (int i = 1; i <= 12; i++) {
            total += money;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + total + " рублей");
        }
        //task 9
        int moneyForDeposit = 29000;
        int deposit = 0;
        for (int i = 1; i <= 12; i++) {
            deposit = deposit + deposit / 100;
            deposit += moneyForDeposit;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + deposit + " рублей");
        }
        //task 10
        for (int i = 1; i <= 10; i++) {
            System.out.println("2 * " + i + " = " + 2 * i);
        }
    }
}