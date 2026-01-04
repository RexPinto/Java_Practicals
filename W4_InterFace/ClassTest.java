package W4_InterFace;
class Address {
    private String city;
    private String country;

    public Address(String c, String co) {
        city = c;
        country = co;
    }

    public String toString() {
        return city + ", " + country;
    }
}

class Person {
    private String name;
    private Address addr;

    public Person(String n, Address a) {
        name = n;
        addr = a;
    }

    public String toString() {
        return "Person: " + name + ", Address: " + addr.toString();
        
    }
}

public class ClassTest {
    public static void main(String[] args) {
        Person p = new Person("Riya", new Address("Bangalore", "India"));
        System.out.println(p);
    }
}
