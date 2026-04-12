//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    // Значения можно легко менять в одном месте
    static String employeeName = "Глеб";
    static String jobTitle = "Старший шаурма-инженер";
    static int salaryRate = 2000;
    static int amountOfShifts = 8;
    static int bonus = 3000;
    static int fineForDefects = 500;
    static int priceForShawarma = 300;
    static int quantityOfSales = 3000;

    // Создаём метод для расчёта зарплаты
    public static int calculateSalary(int shifts, int rate, int bonus, int fine) {
        return (shifts * rate) + bonus - fine;
    }

    // Создаём метод для расчёта выручки
    public static int calculateRevenue(int quantity, int price) {
        return quantity * price;
    }

    public static void main(String[] args) {

        // Используем методы для расчётов
        int salaryWithoutBonus = amountOfShifts * salaryRate;
        int totalSalary = calculateSalary(amountOfShifts, salaryRate, bonus, fineForDefects);
        int revenue = calculateRevenue(quantityOfSales, priceForShawarma);

        // Вывод
        System.out.println("Сотрудник: " + employeeName);
        System.out.println("Должность: " + jobTitle);
        System.out.println("Оплата за смены: " + salaryWithoutBonus);
        System.out.println("Премия: " + bonus);
        System.out.println("Штраф: " + fineForDefects);
        System.out.println("Итоговая зарплата: " + totalSalary);
        System.out.println("Шаурм-выручка: " + revenue);
    }
}