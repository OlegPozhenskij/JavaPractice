package mentorship.roadmap.Java_Core.step4_OOP.topic9_String.task2_StringComparison;

public class StringComparison {
    public static void main(String[] args) {
        String a = "Hello";
        String b = new String("Hello");
        System.out.println(a == b);
        System.out.println(a.equals(b));
    }
}
