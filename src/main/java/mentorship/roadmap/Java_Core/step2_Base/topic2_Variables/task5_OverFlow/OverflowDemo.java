package mentorship.roadmap.Java_Core.step2_Base.topic2_Variables.task5_OverFlow;

public class OverflowDemo {
    public static void main(String[] args) {
        byte b = 127;
        byte newB = (byte) (b + 1);
        System.out.println(newB);
    }
}
