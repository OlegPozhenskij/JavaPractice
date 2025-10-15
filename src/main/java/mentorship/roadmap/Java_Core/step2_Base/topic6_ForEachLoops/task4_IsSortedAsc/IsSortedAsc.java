package mentorship.roadmap.Java_Core.step2_Base.topic6_ForEachLoops.task4_IsSortedAsc;

public class IsSortedAsc {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 2, 4, 3};
        int present = Integer.MIN_VALUE;
        for (int i : arr) {
            if (present <= i) present = i;
            else {
                System.out.println(false);
                return;
            }
        }
        System.out.println(true);
    }
}
