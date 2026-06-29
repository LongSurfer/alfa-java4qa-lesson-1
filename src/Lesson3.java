import java.util.Arrays;

public class Lesson3 {
    public static void main(String[] args) {

        // Корзины покупателей
        String[] petyaBasket = {"курица", "бананы", "творог"};
        String[] kolyaBasket = {"курица", "бананы", "творог"};
        String[] terentiyBasket = {"пиво", "пельмени", "ласка магия черного", "сметана"};

        // 1. Сравнение количества товаров
        System.out.println("1. Сравнение количества товаров");

        // Петя и Коля
        if (petyaBasket.length > kolyaBasket.length) {
            System.out.println("У Пети больше товаров, чем у Коли");
        } else if (petyaBasket.length < kolyaBasket.length) {
            System.out.println("У Коли больше товаров, чем у Пети");
        } else {
            System.out.println("У Пети и Коли одинаковое количество товаров");
        }

        // Петя и Терентий
        if (petyaBasket.length > terentiyBasket.length) {
            System.out.println("У Пети больше товаров, чем у Терентия");
        } else if (petyaBasket.length < terentiyBasket.length) {
            System.out.println("У Терентия больше товаров, чем у Пети");
        } else {
            System.out.println("У Пети и Терентия одинаковое количество товаров");
        }


        // 2. Сравнение состава корзин
        System.out.println("\n2. Сравнение состава корзин");

        if (Arrays.equals(petyaBasket, kolyaBasket)) {
            System.out.println("Корзины Пети и Коли одинаковые");
        } else {
            System.out.println("Корзины Пети и Коли разные");
        }

        if (Arrays.equals(petyaBasket, terentiyBasket)) {
            System.out.println("Корзины Пети и Терентия одинаковые");
        } else {
            System.out.println("Корзины Пети и Терентия разные");
        }

        // 3. Исследование названий товаров
        String[][] baskets = {petyaBasket, kolyaBasket, terentiyBasket};

        String longest = baskets[0][0];
        String shortest = baskets[0][0];

        int totalLength = 0;
        int count = 0;

        for (String[] basket : baskets) {
            for (String product : basket) {

                if (product.length() > longest.length()) {
                    longest = product;
                }

                if (product.length() < shortest.length()) {
                    shortest = product;
                }

                totalLength += product.length();
                count++;
            }
        }

        double average = (double) totalLength / count;

        System.out.println("\n3. Исследование названий");

        System.out.println("Самое длинное название: " + longest);
        System.out.println("Самое короткое название: " + shortest);
        System.out.println("Средняя длина названия: " + average);

        // 4. Проверка паролей
        System.out.println("\n4. Проверка паролей");

        String[] passwords = {
                "Password123",
                "1qwertyZ",
                "myStrongPass"
        };

        for (String password : passwords) {

            boolean isValid = true;

            if (password.length() <= 8) {
                isValid = false;
            }

            if (password.startsWith("1")) {
                isValid = false;
            }

            if (password.endsWith("Z")) {
                isValid = false;
            }

            if (password.contains("1234")) {
                isValid = false;
            }

            if (password.contains("qwerty")) {
                isValid = false;
            }

            System.out.println("пароль '" + password + "' прошел проверку: " + isValid);
        }
    }
}
