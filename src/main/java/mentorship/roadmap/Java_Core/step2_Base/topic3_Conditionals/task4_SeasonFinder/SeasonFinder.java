package mentorship.roadmap.Java_Core.step2_Base.topic3_Conditionals.task4_SeasonFinder;

import java.util.Scanner;

public class SeasonFinder {
    enum Season {
        SPRING("Spring"),
        SUMMER("Summer"),
        FALL("Fall"),
        WINTER("Winter");

        private final String name;

        Season(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public static Season getSeason(int month) {
            if (month < 1 || month > 12) {
                throw new IllegalArgumentException("Invalid: " + month);
            }

            return switch (month) {
                case 12, 1, 2 -> WINTER;
                case 3, 4, 5 -> SPRING;
                case 6, 7, 8 -> SUMMER;
                case 9, 10, 11 -> FALL;
                default -> throw new IllegalStateException("Invalid: " + month);
            };
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            int num = scanner.nextInt();
            Season season = Season.getSeason(num);
            System.out.println(season.getName());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
