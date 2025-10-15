package mentorship.roadmap.Java_Core.step4_OOP.topic12_SuperAnimals;

public class Dog extends Animal {
    private final String breed;

    public Dog(String name, String breed) {
        super(name);
        this.breed = breed;
    }

    @Override
    public void makeSound() {
        System.out.println("Гав!");
    }

    public static void main(String[] args) {
        Animal dog = new Dog("Шарик", "Бульдог");
        dog.makeSound();
    }
}
