package mentorship.roadmap.Java_Core.step5_AdvancedBase.topic2_Exceptions.task2_InvalidAgeException;

public class AgeChecker {
    public static void checkAge(int age) throws InvalidAgeException {
        if (age < 0 || age > 150) {
            throw new InvalidAgeException("Ты походу перепутал!");
        }
    }

    public static void main(String[] args) {
        try {
            checkAge(23);
            checkAge(-23);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
