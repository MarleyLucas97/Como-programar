package cap3;
import java.util.Scanner;

public class EmployeeTest {
    public static void main(String[] args) {
        
        Employee employee1 = new Employee("Mary", "Jane", 1625.00);
        Employee employee2 = new Employee("Socrates", "Diogenes", 2787.00);

        Scanner input = new Scanner(System.in);

        System.out.printf("Employee %s %s%nSalary %.2f%n", employee1.getName(),employee1.getLastName(),employee1.getSalary());
        Double salary = employee1.getSalary();
        Double anualSalary = salary*12;
        System.out.printf("Anual Salary %.2f%n%n", anualSalary);
        
        System.out.printf("Employee %s %s%nSalary %.2f%n", employee2.getName(),employee2.getLastName(),employee2.getSalary());
        salary = employee2.getSalary();
        anualSalary = salary*12;
        System.out.printf("Anual Salary %.2f%n%n", anualSalary);
        
        System.out.printf("Change %s %s's salary: %n", employee1.getName(), employee1.getLastName());
        Double newSalary = input.nextDouble();
        employee1.setSalary(newSalary);
        System.out.printf("%.2f%n%n", employee1.getSalary());
        salary = employee1.getSalary();
        anualSalary = salary*12;
        System.out.printf("Anual Salary %.2f%n%n", anualSalary);

        System.out.printf("Change %s %s's salary: %n", employee2.getName(), employee2.getLastName());
        newSalary = input.nextDouble();
        employee2.setSalary(newSalary);
        System.out.printf("%.2f%n%n", employee2.getSalary());
        salary = employee2.getSalary();
        anualSalary = salary*12;
        System.out.printf("Anual Salary %.2f%n%n", anualSalary);

    }
}
