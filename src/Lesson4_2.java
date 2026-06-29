public class Lesson4_2 {
    public static void main(String[] args) {

        boolean showOnlyIssues = true;
        boolean stopOnThreeCritical = true;

        int totalTests = 100;

        int passCount = 0;
        int flakyCount = 0;
        int bugCount = 0;
        int criticalCount = 0;

        int checkedTests = 0;

        for (int testNumber = 1; testNumber <= totalTests; testNumber++) {

            String status;

            if (testNumber % 3 == 0 && testNumber % 5 == 0) {
                status = "Critical!";
                criticalCount++;
            } else if (testNumber % 3 == 0) {
                status = "Flaky";
                flakyCount++;
            } else if (testNumber % 5 == 0) {
                status = "Bug";
                bugCount++;
            } else {
                status = "Pass";
                passCount++;
            }

            checkedTests++;

            if (!showOnlyIssues || !status.equals("Pass")) {
                System.out.println("Тест #" + testNumber + ": " + status);
            }

            if (stopOnThreeCritical && criticalCount >= 3) {
                System.out.println("\n🚨 Слишком много критических багов — будим тимлида!");
                break;
            }
        }

        System.out.println("\n===== ИТОГИ НОЧНОЙ СМЕНЫ =====");
        System.out.println("Всего тестов: " + checkedTests);
        System.out.println("Pass: " + passCount);
        System.out.println("Flaky: " + flakyCount);
        System.out.println("Bug: " + bugCount);
        System.out.println("Critical: " + criticalCount);
    }
}
