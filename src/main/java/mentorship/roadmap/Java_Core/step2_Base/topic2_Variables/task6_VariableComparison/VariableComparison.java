package mentorship.roadmap.Java_Core.step2_Base.topic2_Variables.task6_VariableComparison;

public class VariableComparison {
    public static void main(String[] args) {
        int a = 123;
        int b = 456;
        if(a == b) {
            System.out.println("Равны");
        } else if (a < b) {
            System.out.println("Меньше");
        } else {
            System.out.println("Больше");
        }
    }
}
