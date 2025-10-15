package mentorship.roadmap.Java_Core.step2_Base.topic6_ForEachLoops.task5_CountSigns;

public class CountSigns {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 0, -4, -5};
        int pos = 0, neg = 0, zeros = 0;
        for (int i : arr) {
            if (i > 0) pos++;
            else if (i < 0) neg++;
            else zeros++;
        }
        System.out.println(pos + " " + neg + " " + zeros);
    }
}
