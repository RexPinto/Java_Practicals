import java.lang.reflect.*;

import W7_Exception_Handling.Exception1;
// reflect package is used to access the metadata of a class at runtime
class Student123{
    public String name;
    private int age;
    int star;

    public Student123(){
        this.name = "Unknown";
        this.age = 0;
    }

    public String toString(){
        return "Name: " + name + ", Age: " + age + ", Star: " + star;
    }
}

public class Reflect{
    public static void main(String[] args) throws Exception1{
        Student123 student=new Student123();

        Class<?> cls=student.getClass();

        System.out.println("Class Name: " + cls.getName());
        System.out.println(cls.getClass().getName());

        Field namefield=cls.getField("name");
        namefield.set(student, "Alice");
        System.out.println(namefield.get(student));

        Field agefield=cls.getDeclaredField("age");
        agefield.setAccessible(true); // to access private field
        agefield.set(student, 20);
        System.out.println(agefield.get(student));

        Field starfield=cls.getDeclaredField("star");
        starfield.set(student, 5);
        System.out.println(starfield.get(student));

        Field[] fields=cls.getDeclaredFields();
        for(Field f : fields){
            System.out.println("Field Name: " + f.getName() + ", Type: " + f.getType());
        }
    }
}