package mentorship.roadmap.Java_Core.step7_StreamApi.topic1_LambdaExpressions.task1_Calculator;

public class CalculatorDemo {
    public static void main(String[] args) {
//        Calculator c = (a , b) -> a + b;
        Calculator c = Integer::sum;
        System.out.println(c.operate(10, 20));
    }
}
