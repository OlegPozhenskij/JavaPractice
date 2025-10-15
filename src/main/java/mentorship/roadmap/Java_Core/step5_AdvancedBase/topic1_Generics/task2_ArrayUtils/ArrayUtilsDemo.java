package mentorship.roadmap.Java_Core.step5_AdvancedBase.topic1_Generics.task2_ArrayUtils;

import java.util.Arrays;

public class ArrayUtilsDemo {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(ArrayUtils.swap(new Integer[]{1, 2, 3, 4, 5}, 1, 3)));
    }
}
