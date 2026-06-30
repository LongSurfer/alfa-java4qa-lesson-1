import java.time.Year;
import java.util.Random;

public class Lesson5 {

    public static void main(String[] args) {

    // Протокол ДАШБОРД

        // 1. Генерация кода доступа
        String code = generateAccessCode();
        // 2. Проверка кода
        boolean isValid = isValidCode(code, 8);
        System.out.println(isValid);
        // 3. Логирование событий
        logEvent("Server protection activated");
        logEvent("Intrusion attempt detected", true);
        // 4. Генерация ID агентов
        int[] seeds = {42, 77, 13};

        for (int seed : seeds) {
            System.out.println(generateAgentId("AGENT", seed));
        }
    }

    // Протокол ГЕНЕРАТОР
    public static String generateAccessCode() {

        int currentYear = Year.now().getValue();
        int lastPart = (int) Math.pow(3, 7);

        return currentYear + "-" + lastPart;
    }

    // Протокол ВАЛИДАТОР
    private static boolean isValidCode(String code, int minLength) {

        return code != null
                && code.length() >= minLength
                && code.contains("-");
    }

    // Протокол ЛОГГЕР
    public static void logEvent(String message) {
        System.out.println("[INFO] {" + message + "}");
    }

    public static void logEvent(String message, boolean isCritical) {

        if (isCritical) {
            System.out.println("[CRITICAL] {" + message + "}");
        } else {
            logEvent(message);
        }
    }

    // Протокол РАНДОМАЙЗЕР
    public static String generateAgentId(String prefix, int seed) {

        Random random = new Random(seed);

        int number = random.nextInt(9000) + 1000;

        return "{" + prefix + "}-{" + number + "}";
    }
}