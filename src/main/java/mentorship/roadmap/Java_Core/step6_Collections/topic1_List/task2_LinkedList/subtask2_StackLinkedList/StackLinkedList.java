package mentorship.roadmap.Java_Core.step6_Collections.topic1_List.task2_LinkedList.subtask2_StackLinkedList;

import java.util.LinkedList;

public class StackLinkedList {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.push(1);
        list.push(2);
        System.out.println(list.pop());
        System.out.println(list.pop());
    }
}
