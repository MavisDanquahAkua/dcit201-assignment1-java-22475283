# DCIT 201 – Java Assignment 1

**Name:** Mavis Danquah  
**Student ID:** 22475283

**GitHub Repository:** [Add your repository link]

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