package mentorship.roadmap.Java_Core.step2_Base.topic3_Conditionals.task5_MaxOfThree;

public class MaxOfThree {
    public static void main(String[] args) {
        int a = 8, b = 2, c = -7;

        if (a <= b) {
            if (b <= c) {
                System.out.println(c);
            } else System.out.println(b);;
        } else if (a <= c) {
            System.out.println(c);
        } else System.out.println(a);

        System.out.println(Math.max(c, Math.max(a, b)));
    }
}
