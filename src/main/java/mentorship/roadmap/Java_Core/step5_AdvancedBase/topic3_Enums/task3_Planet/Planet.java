package mentorship.roadmap.Java_Core.step5_AdvancedBase.topic3_Enums.task3_Planet;

public enum Planet {
    EARTH(12, 1),
    MARS(32, 2),
    JUPITER(54, 5);

    private final int mass;
    private final double radius;
    public static final double G = 6.67430e-11;

    Planet(int mass, double radius) {
        this.mass = mass;
        this.radius = radius;
    }

    public int getMass() {
        return mass;
    }

    public double getRadius() {
        return radius;
    }

    public double surfaceGravity() {
        return G * mass / (radius * radius);
    }
}
