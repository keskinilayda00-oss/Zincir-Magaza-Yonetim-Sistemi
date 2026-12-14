# Chain Store Management System

A Java Swing-based desktop application designed to manage the operations of multi-branch retail stores.

Developed using **Object-Oriented Programming (OOP)** principles, the application provides centralized management of products, inventory, employees, sales, and inter-branch transfers.

## Key Features

- **Central Dashboard:** Main graphical interface for accessing all management modules.
- **Branch Management:** Create and manage multiple store branches.
- **Product & Inventory Management:** Maintain product catalogs and track branch inventory.
- **Inter-Branch Transfers:** Manage product transfers and stock movements between branches.
- **Sales Management:** Record daily sales transactions.
- **Reporting:** Display sales records and general operational reports.
- **Employee Management:** Maintain employee records and manage branch-based assignments.

## Technologies

| Category | Technologies |
|---|---|
| Programming Language | Java |
| GUI Framework | Java Swing |
| GUI Components | AWT |
| Programming Paradigm | Object-Oriented Programming (OOP) |

## Project Structure

| File | Description |
|---|---|
| `AnaEkran.java` | Main application window and navigation |
| `Urun.java` | Product model |
| `Sube.java` | Branch model |
| `Personel.java` | Employee model |
| `UrunPaneli.java` | Product management interface |
| `SubePaneli.java` | Branch management interface |
| `PersonelPaneli.java` | Employee management interface |
| `SatisPaneli.java` | Sales management interface |
| `TransferPaneli.java` | Inter-branch transfer interface |
| `RaporPaneli.java` | Reporting interface |
| `VeriDeposu.java` | In-memory data storage and management |

## Getting Started

### Requirements

- Java Development Kit (JDK)
- Java-compatible IDE or terminal

### Compilation

Open a terminal in the project directory and compile the Java source files:

```bash
javac -encoding UTF-8 *.java
```

### Running the Application

After successful compilation, run the main application class:

```bash
java AnaEkran
```

## Architecture & Design

The application follows object-oriented programming principles by separating core data models, graphical user interfaces, and application-level data management.

The `VeriDeposu` class provides centralized in-memory data storage for the application's object collections.

## Project Scope

This project was developed as an academic software engineering project to practice Java programming, object-oriented design, graphical user interface development, and multi-module application architecture.

---

**Project Type:** Desktop Management Application  
**Language:** Java  
**Interface:** Java Swing  
**Architecture:** Object-Oriented Programming
