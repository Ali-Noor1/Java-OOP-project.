# 🍔 Java OOP Meal Ordering System

This project is a **Java-based Meal Ordering System** built using core Object-Oriented Programming (OOP) principles.  
It simulates a real-world restaurant ordering system with burgers, drinks, sides, and customizable toppings.

---

## 🚀 Features

- Create different types of meals (Regular & Deluxe)
- Add multiple toppings to burgers
- Dynamic pricing based on size and extras
- Itemized bill printing (like a real receipt)
- Special behavior for Deluxe burgers (free extras)
- Clean and reusable OOP design

---

## 🧠 OOP Concepts Used

This project demonstrates strong understanding of:

### 🔹 Encapsulation
- Private fields with public methods (`getters/setters`)
- Controlled access to data

### 🔹 Inheritance
- `Burger` extends `Item`
- `DeluxeBurger` extends `Burger`

### 🔹 Polymorphism
- Method overriding (`getAdjustedPrice()`, `printItem()`)
- Runtime behavior using `instanceof`

### 🔹 Abstraction
- User interacts with simple methods like:
  ```java
  meal.printItemizedList();
