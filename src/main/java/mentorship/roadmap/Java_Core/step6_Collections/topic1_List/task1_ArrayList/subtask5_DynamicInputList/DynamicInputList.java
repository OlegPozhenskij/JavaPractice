package mentorship.roadmap.Java_Core.step6_Collections.topic1_List.task1_ArrayList.subtask5_DynamicInputList;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DynamicInputList {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            String s = scanner.nextLine();
            if (s.equals("стоп")) break;
            list.add(s);
        }
        System.out.println(list);
        System.out.println(list.size());
    }
}
