public class LinkedQueue<T> {
        private Node<T> head, tail;
        private int count;

        LinkedQueue() {
            head = null;
            tail = null;
            count = 0;
        }

        // enqueue
        public void enqueue(T element) {
            Node<T> node = new Node<>(element);
            if (isEmpty()) {
                head = node;
                tail = node;
            } else {
                tail.setNext(node);
                tail = node;
            }
            count++;
        }

        // dequeue
        public T dequeue() {
            if (isEmpty())
                return null;
            T removed = head.getElement();
            head = head.getNext();
            count--;
            if (isEmpty())
                tail = null;
            return removed;
        }

        // first element
        public T first() {
            if (isEmpty())
                return null;
            return head.getElement();
        }

        // last element
        public T last() {
            if (isEmpty())
                return null;
            return tail.getElement();
        }

        // isEmpty
        public boolean isEmpty() {
            return count == 0;
        }

        // size
        public int size() {
            return count;
        }

        // display
        public void display() {
            if (isEmpty())
                return;
            Node<T> currentAddress = head;
            while (currentAddress != null) {
                System.out.println(currentAddress.getElement());
                currentAddress = currentAddress.getNext();
            }
        }

        // clear
        public void clear() {
            head = null;
            tail = null;
            count = 0;
            System.out.println("cleared!");
        }

        
        public static void main(String[] args) {
            LinkedQueue<Order> orders = new LinkedQueue<>();
            orders.enqueue(new Order(1, "haliima", "pizz", 3.5));
            orders.enqueue(new Order(2, "ahmed", "chicken", 6));
            orders.enqueue(new Order(3, "said", "pasta", 3));
            System.out.println("haliima orders: " + orders.size());

            // display orders
            System.out.println("display orders: ");
            orders.display();

            System.out.println("--------------");
            System.out.println("first order: ");
            System.out.println(orders.first());
            System.out.println("--------------");

            System.out.println("processed order: ");
            System.out.println(orders.dequeue());
            System.out.println("--------------");

            System.out.println("remaining orders:");
            System.out.println(orders.size());

            System.out.println("--------------");
            System.out.println("next process: ");
            System.out.println(orders.first());

            System.out.println("--------------");
            System.out.println("last order:");
            System.out.println(orders.last());

            System.out.println("--------------");
            System.out.println("clear orders:");
            orders.clear();

            System.out.println("--------------");
            System.out.println("remaining orders:");
            System.out.println(orders.size());
        }
    }

    class Node<T> {
        private Node<T> next;
        private T element;

        public Node(T element) {
            this.next = null;
            this.element = element;
        }

        public Node() {
            this.next = null;
            this.element = null;
        }

        public Node<T> getNext() {
            return next;
        }

        public void setNext(Node<T> next) {
            this.next = next;
        }

        public T getElement() {
            return element;
        }

        public void setElement(T element) {
            this.element = element;
        }
    }

    class Order {
        private int orderId;
        private String customerName, food;
        private double price;

        public Order(int orderId, String customerName, String food, double price) {
            this.orderId = orderId;
            this.customerName = customerName;
            this.food = food;
            this.price = price;
        }

        public int getOrderId() {
            return orderId;
        }

        public void setOrderId(int orderId) {
            this.orderId = orderId;
        }

        public String getCustomerName() {
            return customerName;
        }

        public void setCustomerName(String customerName) {
            this.customerName = customerName;
        }

        public String getFood() {
            return food;
        }

        public void setFood(String food) {
            this.food = food;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        @Override
        public String toString() {
            return "Order ID: " + orderId + " | Customer: " + customerName + " | Food: " + food + " | Price: $" + price;
        }
    }

