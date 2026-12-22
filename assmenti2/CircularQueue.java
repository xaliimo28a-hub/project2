
import java.util.Scanner;

public class CircularQueue {

    int front, rear, capacity;
    int[] queue;

    CircularQueue(int size) {
        capacity = size;
        queue = new int[capacity];
        front = -1;
        rear = -1;
    }

    boolean isEmpty() {
        return front == -1;
    }

    boolean isFull() {
        return (rear + 1) % capacity == front;
    }

    // Enqueue
    void enqueue(int value) {

        if (isFull()) {
            System.out.println("Error: Queue is full!");
            return;
        }

        if (!isEmpty()) {
            int i = front;

            while (true) {
                if (queue[i] == value) {
                    System.out.println("Duplicate value not allowed!");
                    return;
                }

                if (i == rear)
                    break;

                i = (i + 1) % capacity;
            }
        }

        if (isEmpty())
            front = 0;

        rear = (rear + 1) % capacity;
        queue[rear] = value;

        System.out.println(value + " inserted successfully.");
    }

    // Dequeue
    void dequeue() {

        if (isEmpty()) {
            System.out.println("Error: Queue is empty!");
            return;
        }

        System.out.println("Removed: " + queue[front]);

        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % capacity;
        }
    }

    // Display
    void display() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        System.out.println("Queue elements:");

        int i = front;

        while (true) {
            System.out.print(queue[i] + " ");

            if (i == rear)
                break;

            i = (i + 1) % capacity;
        }

        System.out.println();
    }

    // Search for a specific element
    void search(int value) {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        int i = front;

        while (true) {

            if (queue[i] == value) {
                System.out.println("Element " + value + " found in the queue.");
                return;
            }

            if (i == rear)
                break;

            i = (i + 1) % capacity;
        }

        System.out.println("Element " + value + " not found in the queue.");
    }

    // Main method
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter queue capacity: ");
        int size = input.nextInt();

        if (size <= 0) {
            System.out.println("Capacity must be greater than zero.");
            input.close();
            return;
        }

        CircularQueue cq = new CircularQueue(size);

        int choice;

        do {
            System.out.println("\n===== CIRCULAR QUEUE MENU =====");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Display");
            System.out.println("4. Search");


            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter value: ");
                    int value = input.nextInt();
                    cq.enqueue(value);
                    break;

                case 2:
                    cq.dequeue();
                    break;

                case 3:
                    cq.display();
                    break;

                    case 4:
                    System.out.print("Enter element to search: ");
                    int searchValue = input.nextInt();
                    cq.search(searchValue);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        input.close();
    }
}
