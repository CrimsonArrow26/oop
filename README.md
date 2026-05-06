# OOP Java Practicals — Run Instructions

## How to Compile & Run (General)
```
javac FileName.java
java ClassName
```

---

| Practical | Folder                          | File                    | Run Command              |
|-----------|---------------------------------|-------------------------|--------------------------|
| 01        | Practical01_Calculator          | Calculator.java         | java Calculator          |
| 02        | Practical02_ECommerce           | ECommerce.java          | java ECommerce           |
| 03        | Practical03_MethodOverloading   | MethodOverloading.java  | java MethodOverloading   |
| 04        | Practical04_LibraryManagement   | Library.java            | java Library             |
| 05        | Practical05_ArrayOperations     | ArrayOperations.java    | java ArrayOperations     |
| 06        | Practical06_SingleInheritance   | Inheritance.java        | java Inheritance         |
| 07        | Practical07_InterfacePolymorphism | Shapes.java           | java Shapes              |
| 08        | Practical08_ATMSimulation       | ATM.java                | java ATM                 |
| 09        | Practical09_Multithreading      | Chat.java               | java Chat                |
| 10        | Practical10_JDBC                | EmployeeManagement.java | java EmployeeManagement  |
| 11        | Practical11_JavaFX              | App.java                | java App (see note below)|

---

## Practical 10 — JDBC Setup (MySQL required)
```sql
CREATE DATABASE company_db;
USE company_db;
CREATE TABLE employees (
    emp_id INT PRIMARY KEY,
    name VARCHAR(50),
    department VARCHAR(30),
    salary DOUBLE
);
```
```
javac -cp .;mysql-connector-j-x.x.x.jar EmployeeManagement.java
java  -cp .;mysql-connector-j-x.x.x.jar EmployeeManagement
```
*(Use `:` instead of `;` on Linux/Mac)*

## Practical 11 — JavaFX Setup
Requires JavaFX SDK + Apache Commons Math JAR.
Place weather.csv in the same folder before running.
```
javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls -cp commons-math3-x.x.jar App.java
java  --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls -cp .;commons-math3-x.x.jar App
```
