// package W1_Java_Intro;
public class Student {
    String name;
    int age;
    int marks;

    Student(String name, int marks,int age) {
        this.name = name;
        this.marks = marks;
        this.age = age;
    }
    void getMarks(){
        System.out.println("Marks of "+name+" are: "+marks);
    }

    void setAge(int age) {
        this.age = age;
    }  

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        Student student1 = new Student("Alice", 85,20);  // refernce variable student1 and new creates a objects in heap
        Student student2=student1; // copy of reference variable

        student1.display();
        student2.display();

        student1.getMarks();
        student2.getMarks();

        student1.setAge(21);
        System.out.println("After updating age:");
        student1.display();
    }
}


// interfaces dont need abstract keyword, all methods are abstract by default and also public in nautre so all subsequent methods should be public in their abstract_classes

// for abstract classes we need to use abstract keyword while defining the class and all methods are not public in nature