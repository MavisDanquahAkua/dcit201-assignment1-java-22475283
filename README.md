# DCIT 201 – Java Assignment 1

**Name:** Mavis Danquah Akua
**Student ID:** 22475283

**GitHub Repository:** 

## Question 1: Encapsulation – Mobile Money Wallet

### Files
- `MoMoWallet.java`
- `WalletTest.java`

### How to run

Open the `q1-encapsulation` folder and run:

```bash
javac *.java
java WalletTest
```

### Expected Output

```text
MOBILE MONEY WALLET TESTS
-------------------------
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Withdrawal above balance: false
Withdrawal above daily limit: false
PIN change: true
Invalid phone number caught: Invalid phone number

FINAL WALLET DETAILS
--------------------
Ama Mensah (024****567): GHS 4500.00
Kofi Asare (055****321): GHS 1500.00

Ama's transaction count: 3
Kofi's transaction count: 1
```

### In your README

The `setBalance()` method is not provided because the balance should only change through approved transactions such as deposits, withdrawals and transfers.

The `getPin()` method is not provided because the PIN is confidential and should not be accessible to other classes.

If the balance were public, other classes could change it directly without following the wallet's transaction rules. This could lead to unauthorized changes and incorrect account balances.

### AI Usage

AI tools were used to assist with understanding Java concepts, developing the code, explaining errors and reviewing the implementation. The code was reviewed to help me understand how each part works.





## Question 2: Inheritance (Transport Fares)

### Class Hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Running the Program

Open the `q2-inheritance` folder in your terminal and run:

```bash
javac *.java
java VehicleTest
```

### Expected Output

```text
TRANSPORT FARE TEST
-------------------
Reg: GR-1234-24 | Capacity: 15 | Route: Accra to Madina
Fare for 20 km: GHS 21.00

Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 40.80

Reg: GR-9012-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 40.00

Reg: GR-3456-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 60.00
```

### Why Taxi Cannot Override getRegistrationNumber()

The `getRegistrationNumber()` method in the Vehicle class is declared `final`. In Java, a final method cannot be overridden by a subclass. Therefore, Taxi cannot provide its own implementation of this method.

### Compiler Error

When an attempt is made to override the method in Taxi, the compiler reports an error similar to:

```text
getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle
overridden method is final
```

The error occurs because the method is declared final in the parent class, preventing subclasses from changing its implementation.





## Question 3: Polymorphism (Staff Payroll)

### Running the Program

Open the `q3-polymorphism` folder and run:

```bash
javac *.java
java PayrollTest
```

### Compile-Time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the two `calculateBonus()` methods in the Payroll class. One method accepts an Employee object, while the other accepts an Employee object and a percentage.

### Run-Time Polymorphism

Run-time polymorphism is demonstrated through method overriding in the employee subclasses. The subclasses provide their own implementations of `calculatePay()` and `getRole()`.

### Why Each Employee Prints the Correct Role

Although the array is declared as `Employee[]`, it stores objects of different subclasses. Java determines the actual object type when an overridden method is called. Therefore, each employee displays the correct role and calculates the correct pay.







## Question 4: Abstraction (Student Notification Service)

### Running the Program

Open the `q4-abstraction` folder and run:

```bash
javac *.java
java NotificationTest
```

### Why Notification Is an Abstract Class

Notification is an abstract class because it provides common fields and methods that all notification types share. It also declares abstract methods that subclasses must implement. It cannot be instantiated directly because it represents a general notification rather than a specific notification channel.

### Why Schedulable Is an Interface

Schedulable is an interface because it defines a capability that different notification classes can implement. SMS and email notifications can be scheduled, but push notifications cannot. The interface allows this capability to be shared without forcing every notification type to support scheduling.

### Attempting to Instantiate Notification

Attempting to create an object using:

```java
Notification notification = new Notification("0241234567", "Hello");
```

Produces a compiler error similar to:

```text
Notification is abstract; cannot be instantiated
```

This happens because Java does not allow objects to be created directly from abstract classes. An object must be created from a concrete subclass that implements the required abstract methods.






