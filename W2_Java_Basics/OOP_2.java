class Student{
    static String schoolName="ABC School"; // static variable
    String name;
    int age;

    // constructor
    Student(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String getName(){
        return name;
    }

    public static String getSchoolName(){
        return schoolName;
    }
}

public class OOP_2{

    // void no return type
    // main is the entry point of a java program JVM looks main fn to run
    public static void main(String[] args) {  // static to not make an object
        System.out.println("Hello, World!");

        Student s=new Student("Rex",20);
        //System.out.println("Name: "+s.name);
        System.out.println("Name: "+s.getName());
        
        System.out.println("School Name: "+Student.getSchoolName());  // static methods ad variavles can be called using object as well as class name
    }
}