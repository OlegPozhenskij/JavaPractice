package mentorship.roadmap.Java_Core.step6_Collections.topic4_Map.subtask2_PhoneBook;

import java.util.HashMap;
import java.util.Scanner;

public class PhoneBook {
    public static void main(String[] args) {
        HashMap<String, String> asd = new HashMap<>();
        asd.put("oleg", "123123");
        Scanner scanner = new Scanner(System.in);
        while (true) {
            String s = scanner.nextLine();
            if (s.equals("stop")) break;
            if (asd.containsKey(s)) System.out.println(asd.get(s));
            else System.out.println("не найден");
        }
        System.out.println(asd);
    }
}
