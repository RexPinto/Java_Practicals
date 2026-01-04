
class Student{
    private String name;
    private int age;
    // constructor
    Student(){   // default constructor
        this.name = null;
        this.age = 0;
    }
    Student(String name, int age){ // parameterized  
        this.name = name;
        this.age = age;
    }
    public String getName(){
        return name;
    }
    public int setAge(int age){
        this.age = age;
        return age;
    }
}

public class OOP_1{
    public static void main(String[] args) {
        Student s1=new Student("Rex",20);
        Student s2=new Student("Max",22);

        System.out.println("Name: "+s1.getName());
        System.out.println("Age: "+s1.setAge(21));

        System.out.println("Name: "+s2.getName());
        System.out.println("Age: "+s2.setAge(23));
        // System.out.println(s1.name); Error: name has private access in Student
    } 
}