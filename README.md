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

AI tools were used to assist with code development, explain Java concepts and review the implementation.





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






