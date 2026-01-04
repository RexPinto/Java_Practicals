package W9_Threading;
import java.util.*;

class Cake {
    String name;

    Cake(String n) {
        name = n;
    }

    public String toString() {
        return name;
    }
}

class Bakery {
    LinkedList<Cake> cakes = new LinkedList<>();
    int produced = 0;
    int consumed = 0;

    public synchronized void bakeCake() {
        try {
            while (cakes.size() == 3) {
                wait();
            }

            produced++;
            Cake c = new Cake("Cake " + produced);
            cakes.add(c);

            System.out.println("Producer baked Cake " + produced);

            notifyAll();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public synchronized void supplyCake() {
        try {
            while (cakes.isEmpty()) {
                wait();
            }

            Cake c = cakes.remove();
            consumed++;

            System.out.println("Consumer consumed " + c);

            notifyAll();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class Customer {
    public static void main(String[] args) {
        Bakery bakery = new Bakery();

        for (int i = 0; i < 10; i++) {
            new Thread(() -> bakery.bakeCake()).start();
        }

        for (int i = 0; i < 10; i++) {
            new Thread(() -> bakery.supplyCake()).start();
        }
    }
}