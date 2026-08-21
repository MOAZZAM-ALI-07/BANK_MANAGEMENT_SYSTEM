# Monarch — Bank Management System

Monarch is a desktop **Bank Management System** built in **Java (Swing)**. It simulates real-world banking operations with two separate portals — an **Admin Panel** for managing client accounts and a **Client Panel** for day-to-day banking — backed by file-based data persistence (serialized objects).

---

## Features

- 🏦 **Splash & Selection Screen** — Animated logo splash followed by Admin/Client role selection
- 🔐 **Secure Login** — CNIC & password-based authentication for both admins and clients
- 👨‍💼 **Admin Panel**
  - Register new client accounts (Savings / Current)
  - View leadership/organization info
  - Remove existing client accounts
  - Full account records management
- 👤 **Client Panel**
  - Deposit funds
  - Withdraw funds
  - Apply for a debit/credit card
  - Submit complaints (categorized: Transaction Issue, Card Issue, Account Access, Loan Query, Other)
  - View account details and balance
- 💾 **Persistent Storage** — Account and client data saved locally using Java Serialization (`.dat` / `.ser` files)
- 🎨 **Modern Swing UI** — Custom-styled buttons, forms, and dialogs with a clean, professional look

---

## Tech Stack

- **Language:** Java
- **GUI Framework:** Java Swing (AWT/Swing components)
- **Data Persistence:** Java Serialization (`Serializable` model classes)
- **IDE:** IntelliJ IDEA

---

## Project Structure

```
MONARCH/
├── src/
│   ├── Main.java          # Application entry point
│   ├── GUI.java            # Splash screen, selection screen, login UI
│   ├── Admin.java          # Admin panel — client registration & management
│   ├── Client.java         # Client panel — deposit, withdraw, complaints, card requests
│   ├── Account.java        # Account model (Serializable)
│   └── image/              # UI images/icons/logo
├── accounts.dat            # Serialized account records
├── accounts.ser            # Serialized account objects
├── clients.dat             # Serialized client records
└── MONARCH.iml             # IntelliJ module file
```

---

## How to Run

### Option 1 — Run from IntelliJ IDEA
1. Open the `MONARCH` folder as a project in IntelliJ IDEA.
2. Let the IDE index the project.
3. Run `Main.java`.

### Option 2 — Compile & Run from Terminal
```bash
cd src
javac *.java
java Main
```

---

## How to Use

1. Launch the app — a splash screen appears, followed by the **Admin / Client** selection screen.
2. **As Admin:** Log in, then register new client accounts, remove accounts, or view organization details.
3. **As Client:** Log in with your CNIC & password, then deposit or withdraw funds, apply for a card, or submit a complaint.

---

## 📸 Screenshots

![Screenshot 1](SCREENSHOTS/Screenshot%20(1435).png)
![Screenshot 2](SCREENSHOTS/Screenshot%20(1436).png)
![Screenshot 3](SCREENSHOTS/Screenshot%20(1437).png)
![Screenshot 4](SCREENSHOTS/Screenshot%20(1438).png)
![Screenshot 5](SCREENSHOTS/Screenshot%20(1439).png)
![Screenshot 6](SCREENSHOTS/Screenshot%20(1441).png)
![Screenshot 7](SCREENSHOTS/Screenshot%20(1443).png)
![Screenshot 8](SCREENSHOTS/Screenshot%20(1444).png)
![Screenshot 9](SCREENSHOTS/Screenshot%20(1445).png)
![Screenshot 16](SCREENSHOTS/Screenshot%20(1453).png)
![Screenshot 10](SCREENSHOTS/Screenshot%20(1447).png)
![Screenshot 17](SCREENSHOTS/Screenshot%20(1454).png)
![Screenshot 11](SCREENSHOTS/Screenshot%20(1448).png)
![Screenshot 12](SCREENSHOTS/Screenshot%20(1449).png)
![Screenshot 13](SCREENSHOTS/Screenshot%20(1450).png)
![Screenshot 14](SCREENSHOTS/Screenshot%20(1451).png)
![Screenshot 15](SCREENSHOTS/Screenshot%20(1452).png)

---

## 📄 License

This project was developed as an academic project. Feel free to use it for learning purposes.
