package W9_Threading;
import java.util.*;
class SharedBuffer {
    int data;
    boolean isProduced = false;

    public  void produce(int value) {
        if (isProduced) {
            System.out.println("Producer: Data already produced!");
            return;
        }

        data = value;
        System.out.println("Producer produced: " + value);
        isProduced = true;
    }

    public  void consume() {
        if (!isProduced) {
            System.out.println("Consumer: No data to consume!");
            return;
        }

        System.out.println("Consumer consumed: " + data);
        isProduced = false;
    }
}

class Producer implements Runnable {
    SharedBuffer buffer;

    public Producer(SharedBuffer b) {
        buffer = b;
    }

    public void run() {
        buffer.produce(42);
    }
}

class Consumer implements Runnable {
    SharedBuffer buffer;

    public Consumer(SharedBuffer b) {
        buffer = b;
    }

    public void run() {
        buffer.consume();
    }
}

public class Test {
    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer();

        Thread producer = new Thread(new Producer(buffer));
        Thread consumer = new Thread(new Consumer(buffer));
        producer.start();
        consumer.start();

    }
}
