package W8_Cloning;
import java.util.Scanner;

class Address implements Cloneable{
    String address;
    public Address(String a){
        this.address = a;
    }
    public Address clone() throws CloneNotSupportedException{
        return (Address)super.clone();
    }
}

class Department implements Cloneable{
    String department;
    public Department(String d){
        this.department = d;
    }
    public Department clone() throws CloneNotSupportedException{
        return (Department)super.clone();
    }
}

class Person implements Cloneable{
    public String name;
    public Address address;

    public Person(String n, Address a){
        this.name = n;
        this.address = a;
    }

    public Person clone() throws CloneNotSupportedException{
        Person p = (Person)super.clone();
        p.address = this.address.clone();
        return p;
    }
}

class Employee extends Person {

    public Department department;

    public Employee(String n, Address a, Department d){
        super(n,a);
        this.department = d;
    }

    public Employee clone() throws CloneNotSupportedException{
        Employee e = (Employee)super.clone();
        e.department = this.department.clone();
        return e;
    }

    public void UpdateEmp(String a, String d){
        this.address = new Address(a);
        this.department = new Department(d);
    }

    public String toString(){
        return "Name: "+this.name+
               ", Address: "+this.address.address+
               ", Department: "+this.department.department;
    }
}

public class Cloning {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String n = sc.next();
        String a1 = sc.next();
        String d1 = sc.next();
        String a2 = sc.next();
        String d2 = sc.next();

        try{
            Employee e1 = new Employee(n,new Address(a1),new Department(d1));
            Employee e2 = e1.clone();
            e1.UpdateEmp(a2,d2);

            System.out.println(e1+"\n"+e2);
        }
        catch(CloneNotSupportedException e){
            System.out.println(e);
        }
    }
}
