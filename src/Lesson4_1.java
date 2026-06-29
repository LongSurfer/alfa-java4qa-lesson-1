import java.util.Scanner;

public class Lesson4_1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] parts = new String[5];

        System.out.println("Введите 5 частей сообщения:");

        for (int i = 0; i < parts.length; i++) {
            System.out.print("Часть " + (i + 1) + ": ");

            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("NULL")) {
                System.out.println("Часть сообщения повреждена! Используем резервный фрагмент...");
                parts[i] = "XX";
            } else {
                parts[i] = input;
            }
        }

        StringBuilder message = new StringBuilder();

        for (int i = 0; i < parts.length; i++) {
            message.append(parts[i]);

            if (i < parts.length - 1) {
                message.append("#");
            }
        }

        System.out.println("Расшифрованное послание: " + message);

        scanner.close();
    }
}
