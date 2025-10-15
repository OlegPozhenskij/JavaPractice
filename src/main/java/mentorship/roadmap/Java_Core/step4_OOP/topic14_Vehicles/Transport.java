package mentorship.roadmap.Java_Core.step4_OOP.topic14_Vehicles;

public abstract class Transport {
    private final String model;

    public Transport(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public void move() {}

    public void printInfo() {
        System.out.println(model);
    }
}
