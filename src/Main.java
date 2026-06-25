import entities.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        //---Part 1 - REDING DATA

        System.out.print("How many employees will be registered? ");
        int numReg = sc.nextInt();

        List<Employee> employees = new ArrayList<>();
        int id;

        for (int i = 0; i < numReg; i++) {
            System.out.println("\nEmployee #" + (i + 1));
            do {
                System.out.print("Id: ");
                id = sc.nextInt();
            } while (idExists(employees, id));

            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Salary: ");
            double salary = sc.nextDouble();
            Employee emp = new Employee(id, name, salary);
            employees.add(emp);
        }

        // --- Part 2 - UPDATING SLARY OF GIVEN EMPLOYEE:

        System.out.print("\nEnter the employee id that will have salary increase:");
        int idIncrease = sc.nextInt();

        Employee employee = findEmployeeById(employees, idIncrease);

        if (employee == null) {
            System.out.println("This id does not exist!");
        } else {
            System.out.print("Enter the percentage: ");
            double percentageIncrease = sc.nextDouble();

            employee.increaseSalary(percentageIncrease);
        }

        // --- Part 3 - Print List

        System.out.println("\nList of employee: ");
        for (Employee emp : employees) {
            System.out.println(emp);
        }


        sc.close();
    }

    public static boolean idExists(List<Employee> employees, int id) {
        return employees.stream().anyMatch(employee -> employee.getId() == id);
    }

    public static Employee findEmployeeById(List<Employee> employees, int id) {
        return employees.stream().filter(employee -> employee.getId() == id).findFirst().orElse(null);
    }

}