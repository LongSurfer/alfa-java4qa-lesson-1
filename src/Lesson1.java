public class Lesson1 {

    public static void main(String[] args) {

        String employeeName = "Анна";
        String jobTitle = "Шаурма-мастер";
        int salaryRate = 2500;
        int shiftsAmount = 10;
        int bonusAmount = 4000;
        int fineAmount = 300;
        int unitPrice = 350;
        int soldQuantity = 2500;

        int salaryWithoutBonus = shiftsAmount * salaryRate;
        int totalSalary = salaryWithoutBonus + bonusAmount - fineAmount;
        int revenue = soldQuantity * unitPrice;

        System.out.println("Сотрудник: " + employeeName);
        System.out.println("Должность: " + jobTitle);
        System.out.println("Оплата за смены: " + salaryWithoutBonus);
        System.out.println("Премия: " + bonusAmount);
        System.out.println("Штраф: " + fineAmount);
        System.out.println("Итоговая зарплата: " + totalSalary);
        System.out.println("Шаурм-выручка: " + revenue);
    }
}