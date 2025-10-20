package mentorship.roadmap.Java_Core.step6_Collections.topic1_List.task1_ArrayList.subtask2_SearchIInList;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SearchInList {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("asd1");
        list.add("asd2");
        list.add("asd3");
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        System.out.println(list.contains(s) ? "Найдено" : "Не найдено");
    }
}
