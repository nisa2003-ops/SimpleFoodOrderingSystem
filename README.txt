Online Food Ordering System - Data Structures Project
====================================================

Author: U.N. Nimsitha
Language: Java

----------------------------------------------------
1. PROJECT OVERVIEW
----------------------------------------------------
This project implements a simplified Online Food Ordering System using Java.
It demonstrates the application of core data structures such as LinkedList,
ArrayDeque, PriorityQueue, and Deque to manage menu items, customer orders,
priority queues, undo actions, and end-of-day reports.

----------------------------------------------------
2. FEATURES
----------------------------------------------------
- Dynamic menu management (add, remove, edit items)
- Normal and premium order handling
- Priority queue for urgent or premium orders
- Undo last action (order placement, serving, or menu change)
- End-of-day report sorted by total bill (stable merge sort)

----------------------------------------------------
3. FILE STRUCTURE
----------------------------------------------------
OnlineFoodOrder/
│
├── Main.java
├── MenuItem.java
├── OrderItem.java
├── Order.java
├── OrderManager.java
├── Action.java
├── ActionType.java
└── MenuEdit.java

----------------------------------------------------
4. HOW TO COMPILE AND RUN
----------------------------------------------------
1. Open a terminal in the project folder.
2. Compile all Java files using:
   javac *.java

3. Run the main class:
   java Main

----------------------------------------------------
5. SAMPLE DEMO FLOW
----------------------------------------------------
- Menu is populated with sample items.
- Several orders (normal and priority) are placed.
- Priority orders are served first.
- Undo feature demonstrates reversing last action.
- A stable merge sort generates an end-of-day report
  listing all served orders by total bill (descending).

----------------------------------------------------
6. NOTES
----------------------------------------------------
- Compatible with Java 8 or higher.
- No external libraries required.
- All classes use only standard java.util collections.
- Each core operation includes time complexity comments.
