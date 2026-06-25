package entities;

public class Employee {

    private int id;
    private String name;
    private double salary;

    Employee() {

    }

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Getters
    public String getName() {
        return name;
    }

    public Double getSalary() {
        return salary;
    }

    public Integer getId() {
        return id;
    }

    public void increaseSalary(Double percentage) {
        salary += salary * (percentage / 100);
    }

    @Override
    public String toString() {
        return id + ", " + name + ", " + String.format("$ %.2f", salary);
    }
}
