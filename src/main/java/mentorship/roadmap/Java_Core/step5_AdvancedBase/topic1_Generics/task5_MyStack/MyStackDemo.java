package mentorship.roadmap.Java_Core.step5_AdvancedBase.topic1_Generics.task5_MyStack;

import java.util.ArrayList;

public class MyStackDemo {
    public static void main(String[] args) {
        MyStack<Integer> stack = new MyStack<>(new ArrayList<>());
        stack.push(3);
        stack.push(7);
        stack.push(1);
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.isEmpty());
        System.out.println(stack.getSize());

    }
}
