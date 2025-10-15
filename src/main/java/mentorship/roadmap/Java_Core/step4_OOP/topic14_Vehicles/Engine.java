package mentorship.roadmap.Java_Core.step4_OOP.topic14_Vehicles;

public record Engine(int horsePower) {
    private static int engineCount;

    public Engine(int horsePower) {
        this.horsePower = horsePower;
        engineCount++;
    }

    public static int getEngineCount() {
        return engineCount;
    }
}
