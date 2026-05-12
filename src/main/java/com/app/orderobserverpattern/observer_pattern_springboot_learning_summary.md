# Observer Pattern in Spring Boot — Learning Summary

# Project Overview

Built an:
# Order Processing System

When an order is placed:
- Email notification is sent
- SMS notification is sent
- Inventory is updated
- Analytics is triggered

using:
# Observer Pattern

---

# High-Level Architecture

```text
Client
   |
   v
REST Controller
   |
   v
OrderService
   |
   v
Publish Event
(OrderPlacedEvent)
   |
-------------------------------------
|        |         |               |
v        v         v               v
Email   SMS    Inventory      Analytics
Listener Listener Listener      Listener
```

---

# Core Design Pattern Learned

# Observer Pattern

## Core Idea

```text
One event occurs
    ->
Multiple independent systems react
```

The publisher does NOT know:
- who listens
- how many listeners exist
- what they do

# Loose Coupling

---

# Why Observer Pattern Was Needed

## Without Observer Pattern

```java
placeOrder() {
   sendEmail();
   sendSms();
   updateInventory();
   analytics();
}
```

## Problems

- Giant service class
- Tight coupling
- Hard testing
- Merge conflicts
- Difficult scaling
- Hard maintenance
- Low extensibility

---

# Observer Pattern Solution

Instead of directly calling all services:

```java
publisher.publishEvent(
    new OrderPlacedEvent(order)
);
```

Different listeners react independently.

This improves:
- scalability
- maintainability
- separation of concerns
- extensibility

---

# Project Structure

```text
src/main/java/com/app/orderobserverpattern

├── controller
│     └── OrderController.java
│
├── dto
│     └── OrderRequest.java
│
├── event
│     └── OrderPlacedEvent.java
│
├── listener
│     ├── EmailListener.java
│     ├── SmsListener.java
│     ├── InventoryListener.java
│     └── AnalyticsListener.java
│
├── model
│     └── Order.java
│
├── service
│     └── OrderService.java
│
└── Application.java
```

---

# Key Spring Boot Concepts Learned

## 1. @Component

Registers a class as a Spring Bean.

Without `@Component`:
- Spring does not manage the class
- listeners do not receive events

Example:

```java
@Component
public class EmailListener {
}
```

---

## 2. @EventListener

Marks a method as an event subscriber.

Spring automatically invokes the method when matching event is published.

Example:

```java
@EventListener
public void sendEmail(OrderPlacedEvent event) {
}
```

---

## 3. ApplicationEventPublisher

Used to publish events.

Example:

```java
publisher.publishEvent(
    new OrderPlacedEvent(order)
);
```

---

## 4. Dependency Injection

Spring automatically injects dependencies using constructor injection.

Example:

```java
private final ApplicationEventPublisher publisher;
```

---

## 5. Package Scanning

`Application.java` should be placed in the root package.

Example:

```text
com.app.orderobserverpattern
```

Spring scans:
- current package
- subpackages

Incorrect placement may cause:
- listeners not detected
- controllers not loaded
- beans not registered

---

# Real Enterprise Architecture Concepts Learned

## 1. Loose Coupling

`OrderService` does not know about:
- Email system
- SMS system
- Analytics system
- Inventory system

This improves scalability and maintainability. If in future we want to add more listeners like WhatsApp notification, we can do it without modifying existing code.

---

## 2. Open/Closed Principle

New listeners can be added without modifying existing code.

Examples:
- FraudDetectionListener
- SlackNotificationListener
- KafkaPublisherListener

No modification required in:

```java
OrderService
```

---

## 3. Separation of Concerns

Each listener has one responsibility.

Examples:
- EmailListener → handles email
- SmsListener → handles SMS
- InventoryListener → handles inventory

Cleaner ownership and easier maintenance.

---

## 4. Event-Driven Thinking

We started thinking in terms of:

```text
Events
Publishers
Subscribers
Reactions
```

This is foundational for:
- Kafka
- RabbitMQ
- Microservices
- Async systems
- Domain events

---

# REST API Concepts Learned

## HTTP Methods

| Method | Meaning |
|---|---|
| GET | Fetch data |
| POST | Create data |
| PUT | Update data |
| DELETE | Delete data |

---

# Order API

## Endpoint

```http
POST /orders
```

## Request Body

```json
{
  "orderId": "ORD123",
  "productName": "Laptop",
  "quantity": 1,
  "price": 50000
}
```

---

# Expected Console Output

```text
Order placed successfully: ORD123

EMAIL SENT for order: ORD123

SMS SENT for order: ORD123

Inventory updated for: Laptop

Analytics updated for order: ORD123
```

---

# Testing Concepts Learned

## Unit Testing

We tested:
- event publishing
- listener behavior
- interaction verification

using:
- JUnit
- Mockito
- ArgumentCaptor

---

# Important Testing Insight

Good architecture improves:
# testability

Observer Pattern allows:
- isolated testing
- independent listeners
- easier mocking
- cleaner unit tests

---

# Technical Problems Solved

## 1. Java Version / Gradle Issues

Learned:
- Java 26 setup
- JAVA_HOME configuration
- Gradle toolchain requirements

---

## 2. Package Structure Errors

Important Java rule:

```text
package name == folder structure
```

Example:

```java
package com.app.orderobserverpattern.model;
```

must match:

```text
src/main/java/com/app/orderobserverpattern/model
```

---

## 3. Bean Registration / Build Cache Issues

Learned:
- Spring bean scanning
- stale build issues
- importance of clean rebuild

Command used:

```bash
./gradlew clean build
```

---

## 4. IntelliJ HTTP Client

Learned to test APIs directly inside IntelliJ using `.http` files.

Example:

```http
POST http://localhost:8080/orders
Content-Type: application/json

{
  "orderId": "ORD123",
  "productName": "Laptop",
  "quantity": 1,
  "price": 50000
}
```

---

# Immutability Concept Learned

The `Order` object was created using:

```java
private final String orderId;
```

This made the object immutable.

Benefits:
- safer in multithreading
- safer in event-driven systems
- prevents accidental modification
- easier debugging

---

# Most Important Engineering Insights

## Design Patterns are NOT theory.

They emerge because of:
- scaling teams
- maintainability challenges
- deployment complexity
- testing difficulty
- growing requirements

---

# Key Mental Shift

From:

```text
How to write code?
```

To:

```text
How should systems interact?
```

# Hidden Advanced Concepts Touched

Without realizing, also touched:

1. Dependency Injection
2. SOLID Principles
3. Event-Driven Architecture
4. Immutability
5. Bean Lifecycle
6. Runtime Wiring
7. Build Systems
8. Layered Architecture
9. Testing Best Practices

# Build and Test
## Build

```bash
./gradlew clean build
```
## Run

```bash
./gradlew bootRun
```

# IntelliJ HTTP Client
```
test APIs directly inside IntelliJ using .http files.
```
```aiignore
POST http://localhost:8080/orders
Content-Type: application/json

{
  "orderId": "ORD123",
  "productName": "Laptop",
  "quantity": 1,
  "price": 50000
}
```