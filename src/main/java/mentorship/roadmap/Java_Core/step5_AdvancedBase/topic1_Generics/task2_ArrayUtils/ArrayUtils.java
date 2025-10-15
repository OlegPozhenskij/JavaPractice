package mentorship.roadmap.Java_Core.step5_AdvancedBase.topic1_Generics.task2_ArrayUtils;

public class ArrayUtils {
    public static <T> T[] swap(T[] array, int i, int j) {
        while (i < j) {
            T buff = array[i];
            array[i] = array[j];
            array[j] = buff;
            i++; j--;
        }
        return array;
    }
}
