package mentorship.roadmap.Java_Core.step2_Base.topic3_Conditionals.task3_DayOfWeek;

import java.util.Scanner;

public class DayOfWeek {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            int numOfDay = scanner.nextInt();
            String res = "Today: %s, it's %s.";
            String dayName; String dayType;
            switch (numOfDay) {
                case 1:
                   dayName = "Monday"; dayType = "Work";
                    break;
                case 2:
                    dayName = "Tuesday"; dayType = "Work";
                    break;
                case 3:
                    dayName = "Wednesday"; dayType = "Work";
                    break;
                case 4:
                    dayName = "Thursday"; dayType = "Work";
                    break;
                case 5:
                    dayName = "Friday"; dayType = "Work";
                    break;
                case 6:
                    dayName = "Saturday"; dayType = "Rest";
                    break;
                case 7:
                    dayName = "Sunday"; dayType = "Rest";
                    break;
                default:
                    System.out.println("Invalid");
                    return;
            }
            System.out.printf(res, dayName, dayType);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
