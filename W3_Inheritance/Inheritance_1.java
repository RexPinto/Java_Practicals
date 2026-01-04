package W3_Inheritance;
class Employee{
    private String name;
    private double salary;
    public Employee(){
        this.name = "Unknown";
        this.salary = 0.0;
    }
    public Employee(String name, double salary){
        this.name = name;
        this.salary = salary;
    }
    public String getName(){
        return name;
    }
    public double getSalary(){
        return salary;
    }

}

class Manager extends Employee{
    private String department;
    public Manager(String name, double salary, String department){
        super(name, salary); // calling the parent class to inialise all the emp basiic details

        // if super is not called a default cons is called by java to the parent default constructor
        this.department = department;
    }
    public String getDepartment(){
        return department;
    }
}

public class Inheritance_1 {
    public static void main(String[] args) {
        Employee emp = new Employee("Alice", 50000);
        Manager mgr = new Manager("Bob", 80000, "Sales");

        Employee emp1=new Manager("Charlie",90000,"HR");

        System.out.println("Employee Name: " + emp.getName());
        System.out.println("Employee Salary: " + emp.getSalary());

        System.out.println("Manager Name: " + mgr.getName());
        System.out.println("Manager Salary: " + mgr.getSalary());
        System.out.println("Manager Department: " + mgr.getDepartment());

        System.out.println("Employee1 Name: " + emp1.getName());
        System.out.println("Employee1 Salary: " + emp1.getSalary());
        // we cant call fns of manager using emp1 as its reference type is employee
    }
}