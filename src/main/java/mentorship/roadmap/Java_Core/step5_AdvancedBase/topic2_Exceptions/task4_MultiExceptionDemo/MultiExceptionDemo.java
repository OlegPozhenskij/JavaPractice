package mentorship.roadmap.Java_Core.step5_AdvancedBase.topic2_Exceptions.task4_MultiExceptionDemo;

public class MultiExceptionDemo {
    public static void main(String[] args) {
        Integer[] integers = {1, 2, 3, 4, 5, null, 7, 8, 9, 10};

        try {
            System.out.println(integers[20]);
            System.out.println(integers[5].equals(5));
        } catch (NullPointerException | ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        }
    }
}
