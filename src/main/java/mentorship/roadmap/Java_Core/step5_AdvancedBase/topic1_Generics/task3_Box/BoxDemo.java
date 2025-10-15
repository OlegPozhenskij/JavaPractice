package mentorship.roadmap.Java_Core.step5_AdvancedBase.topic1_Generics.task3_Box;

public class BoxDemo {
    public static void main(String[] args) {
        Box<Integer> boxInt = new Box<>();
        boxInt.setValue(12);
        System.out.println(boxInt.getValue());

        boxInt.setValue(32);
        System.out.println(boxInt.getValue());
    }
}
