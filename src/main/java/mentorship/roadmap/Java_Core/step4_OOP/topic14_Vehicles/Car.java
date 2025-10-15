package mentorship.roadmap.Java_Core.step4_OOP.topic14_Vehicles;

public class Car extends Transport {
    private final Engine engine;

    public Car(String model, Engine engine) {
        super(model);
        this.engine = engine;
    }

    @Override
    public void move() {
        System.out.printf("Автомобиль %s едет с мощностью %s л.с. \n", getModel(), engine.horsePower());
    }

    public static void main(String[] args) {
        Transport car1 = new Car("Toyota", new Engine(300));
        Transport car2 = new Car("Audi", new Engine(500));

        car1.move();
        car2.move();

        System.out.println(Engine.getEngineCount());
    }
}
