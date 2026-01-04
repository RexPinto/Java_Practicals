class Box<T> {  // generic class with type quantifier parameter so whatever we give everything will be that type in this class for that instance
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}

public class class_generic {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<Integer>(123);
        Box<String> strBox = new Box<>("Hello Generics");

        Box<Number> num = new Box<>(12.00);

        System.out.println("Integer Value: " + intBox.getValue());
        System.out.println("String Value: " + strBox.getValue());
        System.out.println("Number Value: " + num.getValue());
    }
}