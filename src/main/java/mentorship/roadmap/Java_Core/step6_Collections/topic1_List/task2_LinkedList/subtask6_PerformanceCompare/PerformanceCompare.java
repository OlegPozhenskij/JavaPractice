package mentorship.roadmap.Java_Core.step6_Collections.topic1_List.task2_LinkedList.subtask6_PerformanceCompare;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Timer;

public class PerformanceCompare {
    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new LinkedList<>();
        long start1 = System.nanoTime();
        for (int i = 0; i < 1000000; i++) {
            list1.add(i);
        }
        long end1 = System.nanoTime();
        long dur1 = (end1 - start1) / 1_000_000;
        System.out.println("Время выполнения конец arr: " + dur1 + " мс");

        long start2 = System.nanoTime();
        for (int i = 0; i < 1000000; i++) {
            list2.add(i);
        }
        long end2 = System.nanoTime();
        long dur2 = (end2 - start2) / 1_000_000;
        System.out.println("Время выполнения конец lin: " + dur2 + " мс");

//---------------

        long start3 = System.nanoTime();
        for (int i = 0; i < 1000000; i++) {
            list1.add(i);
        }
        long end3 = System.nanoTime();
        long dur3 = (end3 - start3) / 1000000;
        System.out.println("Время выполнения начало arr: " + dur3 + " мс");

        long start4 = System.nanoTime();
        for (int i = 0; i < 1000000; i++) {
            list2.add(i);
        }
        long end4 = System.nanoTime();
        long dur4 = (end4 - start4) / 1000000;
        System.out.println("Время выполнения начало lin: " + dur4 + " мс");

    }
}
