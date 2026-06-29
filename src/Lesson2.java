import java.util.Random;

public class Lesson2 {
    public static void main(String[] args) {

        Random random = new Random();

        int age = random.nextInt(100);

        double moneyAmount = random.nextDouble() * 200000;
        double contribution = moneyAmount * 0.075;

        boolean hasInvitation = false;
        boolean isBlacklisted = false;

        boolean isAdult = age >= 18;
        boolean hasInvitationOrEnoughMoney = hasInvitation || (moneyAmount > 50000);
        boolean isNotBlacklisted = !isBlacklisted;
        boolean isAllowed = isAdult && hasInvitationOrEnoughMoney && isNotBlacklisted;


        System.out.println("Возраст: " + age);
        System.out.println("Сумма на счёте: " + Math.round(moneyAmount * 100.0) / 100.0);
        System.out.println("Есть приглашение: " + hasInvitation);
        System.out.println("В чёрном списке: " + isBlacklisted);
        System.out.println("Совершеннолетний: " + isAdult);
        System.out.println("Есть приглашение или денег > 50000: " + hasInvitationOrEnoughMoney);
        System.out.println("Не в чёрном списке: " + isNotBlacklisted);
        System.out.println("Пользователь проходит: " + isAllowed);
        System.out.println("Обязательный добровольный взнос: " + Math.round(contribution * 100.0) / 100.0);
    }
}
