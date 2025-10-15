package mentorship.roadmap.Java_Core.step2_Base.topic6_ForEachLoops.task1_ForEachPositive;

public class ForEachPositive {
    public static void main(String[] args) {
        int[] arr = new int[]{1, -2, 3, -4, 5};
        for (int i : arr) {
            if (i > 0) System.out.println(i);
        }
    }
}
