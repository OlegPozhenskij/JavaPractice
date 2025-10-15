package mentorship.roadmap.Java_Core.step4_OOP.topic10_Statics.task3_Config;

public class Config {
    private static String configVersion;

    static { // обычно нужен для сложной инициализации переменной с вызовами других методов в этом блоке
        configVersion = "v1.2.4";
    }

    public static void displayConfig() {
        System.out.println(configVersion);
    }
}
