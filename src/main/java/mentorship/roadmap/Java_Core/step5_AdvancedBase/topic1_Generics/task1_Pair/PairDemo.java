package mentorship.roadmap.Java_Core.step5_AdvancedBase.topic1_Generics.task1_Pair;

public class PairDemo {
    public static void main(String[] args) {
        Pair<String, Integer> strIntPair = new Pair<>("Str", 4);
        System.out.println(strIntPair.getSecond());
        System.out.println(strIntPair.getFirst());

        strIntPair.setFirst("Asd");
        strIntPair.setSecond(123);

        System.out.println(strIntPair.getSecond());
        System.out.println(strIntPair.getFirst());
    }
}
