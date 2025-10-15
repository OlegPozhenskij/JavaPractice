package mentorship.roadmap.Java_Core.step2_Base.topic2_Variables.task3_SwapValues;

public class SwapValues {
    public static void main(String[] args) {
        int a = 30;
        int b = -50;
        System.out.println(a + " и " + b);
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println(a + " и " + b);
    }
}
