package mentorship.roadmap.Java_Core.step2_Base.topic3_Conditionals.task1_GradeBonus;

import java.util.Scanner;

public class GradeBonus {
    public static void main(String[] args) {
        int res = 0;
        Scanner scanner = new Scanner(System.in);
        try {
            int val = Integer.parseInt(scanner.nextLine());
            switch (val){
                case 5: res += 100;
                    break;
                case 4: res += 75;
                    break;
                case 3: res += 50;
                    break;
                default: res = 0;
            }
            System.out.println(res);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
