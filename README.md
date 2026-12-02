
# 🧁 Sweet Cupcake Shop Management System

### Java-Based Desktop Management Application

A Java-based desktop application developed to manage cupcake details and cashier accounts through a graphical user interface with role-based functionality.

---

## 📌 Project Overview

Sweet Cupcake Shop Management System is an academic software project designed to simplify cupcake product management.

The system supports two user roles:

- **Manager** — Manage cupcake details and create cashier accounts.
- **Cashier** — View, add, and search cupcake details.

The project demonstrates practical knowledge of Java programming, Object-Oriented Programming (OOP), GUI development, authentication, and file handling.

---

## ✨ Key Features

### 🔐 Authentication

- Username and password validation
- Manager and Cashier login
- Role-based access control
- Invalid login notifications

### 👩‍💼 Manager Features

- View cupcake details
- Add new cupcakes
- Search cupcakes by category
- Create cashier accounts
- Access manager-specific functionality

### 👤 Cashier Features

- View available cupcakes
- Add cupcake details
- Search cupcakes by category
- Restricted access to cashier account creation

### 💾 Data Management

- Store cupcake details using text files
- Load existing cupcake records
- Save newly added cupcake details
- Manage cupcake IDs, names, categories, and prices

---

## 🧩 Object-Oriented Programming Concepts

| OOP Concept | Implementation |
|---|---|
| Encapsulation | Private attributes and getter methods in the Cupcake class |
| Inheritance | Cashier extends User, and Manager extends Cashier |
| Polymorphism | Overridden login methods |
| Abstraction | Abstract User class and login method |

---

## 🛠️ Technologies Used

| Category | Technology |
|---|---|
| Programming Language | Java |
| User Interface | Java Swing |
| Programming Paradigm | Object-Oriented Programming |
| Data Storage | Text Files |
| Build Tool | Apache Ant |
| Development IDE | Apache NetBeans |
| Code Editor | Visual Studio Code |
| Version Control | Git, GitHub |

---

## 📸 Project Screenshots

### 🔐 Login Screen

![Login Screen](docs/screenshots/login.png)

### 👩‍💼 Manager Main Menu

![Manager Menu](docs/screenshots/manager-menu.png)

### 🧁 View Cupcake Details

![View Cupcakes](docs/screenshots/view-cupcakes.png)

### ➕ Add Cupcake

![Add Cupcake](docs/screenshots/add-cupcake.png)

### 🔍 Search Cupcake

![Search Cupcake](docs/screenshots/search-cupcake.png)

### 👤 Create Cashier Account

![Create Cashier](docs/screenshots/create-cashier.png)

### 💻 Cashier Main Menu

![Cashier Menu](docs/screenshots/cashier-menu.png)

---

## 📁 Project Structure

```text
SweetCupcakeShop/
│
├── data/
│   ├── cupcakes.txt
│   └── users.txt
│
├── docs/
│   └── screenshots/
│       ├── login.png
│       ├── manager-menu.png
│       ├── view-cupcakes.png
│       ├── add-cupcake.png
│       ├── search-cupcake.png
│       ├── create-cashier.png
│       └── cashier-menu.png
│
├── nbproject/
│
├── src/
│   └── sweetcupcakeshop/
│       ├── Cashier.java
│       ├── Cupcake.java
│       ├── CupcakeManager.java
│       ├── FileHandler.java
│       ├── LoginFrame.form
│       ├── LoginFrame.java
│       ├── Main.java
│       ├── MainFrame.java
│       ├── MainMenu.form
│       ├── MainMenu.java
│       ├── Manager.java
│       ├── SweetCupcakeShop.java
│       └── User.java
│
├── .gitignore
├── build.xml
├── manifest.mf
└── README.md
```

---

## 💻 Local Installation

### 📋 Requirements

- Java Development Kit (JDK 21 or newer)
- Visual Studio Code or Apache NetBeans
- Git (optional)

### ⚙️ Setup Instructions

#### Step 1 — Download the Project

Clone or download the repository using the GitHub Code button.

#### Step 2 — Open the Project

Open the project folder in Visual Studio Code.

#### Step 3 — Verify Java Installation

```powershell
java -version
javac -version
```

#### Step 4 — Compile the Application

Run the following command from the project root directory:

```powershell
javac -d build/classes src/sweetcupcakeshop/*.java
```

#### Step 5 — Run the Application

```powershell
java -cp build/classes sweetcupcakeshop.LoginFrame
```

### 🔑 Demo Login Credentials

| Role | Username | Password |
|---|---|---|
| Manager | admin | 1234 |
| Cashier | cashier | 1234 |

These credentials are intended for academic demonstration only.

---

## 🔐 Security Notes

- Basic username and password authentication.
- Role-based access restrictions.
- Default demo credentials are hardcoded.
- Generated build files and private IDE settings are excluded from version control.
- Newly created cashier accounts are stored in memory and are not persisted after restarting the application.

This application is intended for educational purposes and requires further security improvements before production use.

---

## 🚀 Project Status

**Status: Completed Academic Project / Portfolio Demonstration**

The application has been compiled and launched successfully in a local Windows development environment.

---

## 🔮 Future Improvements

- Modern graphical user interface
- MySQL database integration
- Secure password hashing
- Persistent cashier account storage
- Update and delete cupcake functionality
- Enhanced input validation
- Sales and billing management
- Automated testing

---

## 👩‍💻 Developer

Software Engineering Undergraduate


### 🔗 Connect With Me

- 💻 [GitHub](https://github.com/hansaneesewwandi)
- 💼 [LinkedIn](https://linkedin.com/in/hansanee-sewwandi-se/)
- 🌐 [Portfolio](https://hansaneesewwandi.github.io/hansanee-portfolio/)


---

## ⭐ Sweet Cupcake Shop Management System

Developed as a Software Engineering academic project to demonstrate practical Java programming, Object-Oriented Programming, GUI development, and file handling skills.

Thank you for exploring Sweet Cupcake Shop Management System! 🧁
