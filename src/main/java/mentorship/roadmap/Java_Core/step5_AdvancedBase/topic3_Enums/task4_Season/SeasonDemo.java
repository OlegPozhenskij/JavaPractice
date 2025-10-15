package mentorship.roadmap.Java_Core.step5_AdvancedBase.topic3_Enums.task4_Season;

public class SeasonDemo {
    public static void main(String[] args) {
        for (Season s : Season.values()) {
            System.out.println(s.toString());
        }
    }
}
