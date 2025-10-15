package mentorship.roadmap.Java_Core.step5_AdvancedBase.topic1_Generics.task5_MyStack;

import java.util.ArrayList;

public class MyStack<T> {
    private final ArrayList<T> stack;

    public MyStack(ArrayList<T> stack) {
        this.stack = stack;
    }

    public void push(T element) {
        stack.addLast(element);
    }

    public T pop() {
        T last = stack.getLast();
        stack.removeLast();
        return last;
    }

    public T peek() {
        return stack.getLast();
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }

    public int getSize() {
        return stack.size();
    }
}
