package mentorship.roadmap.Java_Core.step2_Base.topic3_Conditionals.task3_DayOfWeek;

import java.util.Scanner;

public class DayOfWeek2 {
    enum Day {
        MONDAY("Monday","Work"),
        TUESDAY("Tuesday","Work"),
        THURSDAY("Thursday", "Work"),
        FRIDAY("Friday", "Work"),
        SATURDAY("Saturday", "Rest"),
        SUNDAY("Sunday", "Rest");

        private final String name;
        private final String type;

        Day(String name, String type) {
            this.name = name;
            this.type = type;
        }

        public String getName() {
            return name;
        }
        public String getType() {
            return type;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            int num = scanner.nextInt();

            if (num < 1 || num > 7) {
                System.out.println("Invalid");
                return;
            }

            Day day = Day.values()[num - 1];
            System.out.printf("Today: %s, it's %s.", day.getName(), day.getType());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
