package mentorship.roadmap.Java_Core.step5_AdvancedBase.topic3_Enums.task4_Season;

public enum Season {
    WINTER(-19), SPRING(-5), SUMMER(18), FALL(5);

    private final double avgTemp;

    Season(double avgTemp) {
        this.avgTemp = avgTemp;
    }

    public double getAvgTemp() {
        return avgTemp;
    }

    @Override
    public String toString() {
        return String.format("Season: %s, Avg Temp: %s°C", this.name(), getAvgTemp());
    }
}
