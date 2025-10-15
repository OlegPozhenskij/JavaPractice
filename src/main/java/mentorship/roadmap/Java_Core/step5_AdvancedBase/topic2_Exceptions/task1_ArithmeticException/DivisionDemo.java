package mentorship.roadmap.Java_Core.step5_AdvancedBase.topic2_Exceptions.task1_ArithmeticException;

public class DivisionDemo {
    public static void main(String[] args) {
        int a = 5;
        int b = 0;

        try {
            int c = a / b;
            System.out.println(c);
        } catch (ArithmeticException e) {
            System.out.println("Вы к сожалению не можете делить эти 2 числа!");
            System.out.println(e.getMessage());
        }
    }
}
