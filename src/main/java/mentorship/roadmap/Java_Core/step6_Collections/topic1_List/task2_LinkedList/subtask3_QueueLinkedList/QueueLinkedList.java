package mentorship.roadmap.Java_Core.step6_Collections.topic1_List.task2_LinkedList.subtask3_QueueLinkedList;

import java.util.LinkedList;

public class QueueLinkedList {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.offer("1");
        list.offer("2");
        list.offer("3");
        list.poll();
        System.out.println(list);
    }
}
