package mentorship.roadmap.Java_Core.step2_Base.topic5_Arrays.task1_CountOccurrences;

public class CountOccurrences {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 5, 3, 4, 5, 6, 5};
        int sum = 0;
        for (int i : arr) {
            if (i == 5) sum++;
        }
        System.out.println(sum);
    }
}
