# SecureBank — Banking Management System
## Java OOP Mini Project (Swing GUI)

---

## Project Structure

```
banking_system/
├── Main.java           ← Entry point
├── Bank.java           ← Business logic, account management
├── Account.java        ← Account entity (OOP: Encapsulation)
├── Transaction.java    ← Transaction record (Serializable)
├── FileHandler.java    ← File persistence (Serialization)
├── Utils.java          ← Utility/helper methods
├── LoginGUI.java       ← Login screen (Swing)
├── RegisterGUI.java    ← Registration screen (Swing)
└── DashboardGUI.java   ← Main banking dashboard (Swing)
```

---

## Prerequisites

- **Java JDK 11 or higher** (JDK, not just JRE)
- Download from: https://adoptium.net or https://www.oracle.com/java/

---

## How to Compile and Run

### Step 1 — Navigate to the folder containing `banking_system/`

```bash
cd /path/to/project
```

*(The `banking_system/` folder must be a subdirectory of your working directory.)*

### Step 2 — Compile all Java files

```bash
javac banking_system/*.java
```

### Step 3 — Run the application

```bash
java banking_system.Main
```

---

## How to Use

1. **Launch** → Login screen appears
2. **Register** → Click "Create New Account" → Fill in name, password, initial deposit → Note your account number
3. **Login** → Enter the account number shown after registration + your password
4. **Dashboard** → Use the action buttons:
   - 💰 **Deposit Money** — Enter an amount to credit
   - 💸 **Withdraw Money** — Enter an amount to debit (overdraft prevented)
   - 📊 **Check Balance** — Shows a pop-up with current balance
   - 📋 **View Transactions** — Refreshes the transaction history panel
   - **Logout** → Returns to Login screen

---

## Data Persistence

Account data is saved to `accounts.dat` (binary serialized file) in the **same folder where you run the `java` command**.

The file is automatically created on first account registration and loaded on every startup.

---

## OOP Concepts Demonstrated

| Concept         | Where                                                      |
|-----------------|------------------------------------------------------------|
| Encapsulation   | `Account.java` — private fields, public methods            |
| Abstraction     | `Bank.java` — hides storage details from GUI               |
| Serialization   | `FileHandler.java` — `ObjectOutputStream / InputStream`    |
| Exception Handling | All classes — `try/catch` for IO, invalid input, auth   |
| Composition     | `DashboardGUI` uses `Bank` and `Account` objects           |
| Event-Driven    | All GUI classes — `ActionListener`, `MouseAdapter`         |

---

## Time & Space Complexity

| Operation         | Time       | Space  |
|-------------------|------------|--------|
| Account lookup    | O(1) avg   | O(n)   |
| Deposit/Withdraw  | O(1)       | O(1)   |
| Transaction list  | O(t)       | O(t)   |
| Load/Save file    | O(n)       | O(n)   |

*n = number of accounts, t = number of transactions*

---

## Files Generated at Runtime

- `accounts.dat` — serialized account data (auto-created)

---

*Developed as a Java academic mini-project demonstrating OOP, Data Structures, Exception Handling, and File Handling with Swing GUI.*
