package mentorship.roadmap.Java_Core.step2_Base.topic2_Variables.task4_DownCasting;

public class DownCasting {
    public static void main(String[] args) {
        double d = 123.456;
        int i = (int) d;
        System.out.println("Равны ли d=" + d + " и i=" + i + "? Ответ: " + (d == i));
    }
}
