## 🏥 Hospital Management System (HMS)

A professional desktop application built with **Java (Swing)** and **SQLite** designed to streamline hospital operations, patient record-keeping, and clinical diagnostics.

---

## 🚀 Key Features

* **Patient Registration**: Efficiently add new patient profiles including personal details and contact information.
* **Clinical Diagnosis**: Record symptoms, diagnoses, and prescribed medications in a dedicated module.
* **Ward & Bed Management**: Track ward requirements (General, Single, Duo) and update patient status accordingly.
* **Search & Retrieval**: Instant search functionality to retrieve patient records and visit history using unique IDs.
* **History Tracking**: View a comprehensive medical history for every registered patient.

---

## 🛠️ Project Setup

### 1. Prerequisites
* **Java Development Kit (JDK 8)** or higher.
* **Apache NetBeans IDE**.
* **Libraries**:
    * `sqlite-jdbc.jar`: For database connectivity.
    * `rs2xml.jar`: Required for populating UI tables (DbUtils).

### 2. Installation
1.  Clone or download the project source code.
2.  Open the project in **NetBeans**.
3.  Add the required JAR files to the **Libraries** folder.
4.  Ensure the file `Patient` is located in the project root directory.
5.  Run `login.java` to start the application.

---

## 📂 Project Architecture

* **`hospital.management.system`**: Contains the core UI logic and JFrame forms.
* **`hospital.management.system.db`**: Handles database connection via `DBConniction.java`.
* **`Assets`**: Stores graphical resources (icons, backgrounds) used in the GUI.

---

## 🔧 Troubleshooting

### "Uncompilable code - cannot find symbol"
This common GUI error occurs if a variable name in the Java code doesn't match the component name in the Design tab.
* **Fix**: Verify that components like `edt_address` are correctly named in the "Change Variable Name" property within NetBeans.

### Asset Loading
If images or icons fail to load, ensure that the file paths are correctly mapped in the `initComponents()` method. Using `getClass().getResource()` is recommended for portability.

---

## 📝 Developer Notes
* **Data Integrity**: The system utilizes SQL Transactions (`setAutoCommit(false)`) to ensure that diagnosis and ward updates are atomic.
* **User Experience**: Includes real-time validation to prompt users if required fields are missing during data entry.

---
