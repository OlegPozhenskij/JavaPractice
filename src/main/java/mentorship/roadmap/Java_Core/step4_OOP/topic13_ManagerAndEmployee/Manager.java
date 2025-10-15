package mentorship.roadmap.Java_Core.step4_OOP.topic13_ManagerAndEmployee;

public class Manager extends Employee {
    private final int bonus;

    public Manager(String name, int salary, int bonus) {
        super(name, salary);
        this.bonus = bonus;
    }

    @Override
    public int getAnnualSalary() {
        return super.getAnnualSalary() + bonus;
    }

    public static void main(String[] args) {
        Employee employee1 = new Manager("Oleg", 6000, 300);
        Employee employee2 = new Manager("Den", 5000, 100);

        System.out.println(Employee.getCount());
    }
}
