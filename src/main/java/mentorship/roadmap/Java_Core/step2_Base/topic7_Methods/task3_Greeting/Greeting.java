package mentorship.roadmap.Java_Core.step2_Base.topic7_Methods.task3_Greeting;

public class Greeting {
    private static String getGreeting(String name) {
        return String.format("Привет, %s!", name);
    }

    public static void main(String[] args) {
        System.out.println(getGreeting("Oleg"));
    }
}
