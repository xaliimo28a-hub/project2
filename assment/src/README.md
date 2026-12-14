# README – Linked Queue Order Management System

## 1. Project Name
Linked Queue Order Management System

## 2. Project Description
This project is developed using Java. It is used to manage customer food orders using a Linked Queue data structure.

The Queue follows the FIFO (First In, First Out) principle. This means the first order added is the first order removed.

## 3. Classes Used

The project contains three classes:

- **LinkedQueue<T>:** Manages customer orders.
- **Node<T>:** Stores data and connects nodes.
- **Order:** Stores customer order information.

## 4. Variables Used

**LinkedQueue Class:**
- `head`: Points to the first node.
- `tail`: Points to the last node.
- `count`: Stores the number of orders.

**Node Class:**
- `next`: Points to the next node.
- `element`: Stores the data.

**Order Class:**
- `orderId`: Stores the order ID.
- `customerName`: Stores the customer name.
- `food`: Stores the food name.
- `price`: Stores the food price.

## 5. Methods Used

- `enqueue()`: Adds a new order.
- `dequeue()`: Removes the first order.
- `first()`: Returns the first order.
- `last()`: Returns the last order.
- `isEmpty()`: Checks if the queue is empty.
- `size()`: Returns the number of orders.
- `display()`: Displays all orders.
- `clear()`: Removes all orders.

## 6. Main Method

The main method performs the following operations:

1. Creates a Linked Queue.
2. Adds three customer orders.
3. Displays all orders.
4. Shows the first order.
5. Removes the first order.
6. Displays the remaining orders.
7. Shows the last order.
8. Clears all orders.
9. Displays the final queue size.

## 7. Technologies Used

- Programming Language: Java
- Data Structure: Linked Queue
- Concept: FIFO (First In, First Out)

## 8. Conclusion

This project demonstrates how to use a Linked Queue in Java to manage customer food orders. It uses different methods to add, remove, display, and clear orders.