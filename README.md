<h1 align="center">Clothing Store Management System</h1>

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/Eclipse-2C2255?style=for-the-badge&logo=eclipse&logoColor=white" alt="Eclipse" />
</p>

## 📋 Project Description
Desktop application developed in **Java** using the **Swing** library for the Graphical User Interface (GUI). 

This system enables the comprehensive management of a clothing store, facilitating the administration of products, clients, and sales staff. It handles the entire sales process, from transaction processing to detailed report generation, ensuring efficient inventory control without a traditional database engine.

## 🚀 Key Features
* **Inventory Management (CRUD):** Add, modify, list, and delete products effectively.
* **User Management:** Database maintenance for Clients and Sellers.
* **Sales System:** Transaction processing, total amount calculation, and invoice generation.
* **Reports:** Visualization of key data such as current stock, sales history, and general listings.
* **Authentication:** Login and registration module to ensure secure access to the system.

## 🛠️ Tech Stack
* **Language:** Java (JDK 8+)
* **GUI:** Java Swing (JFrame, JMenu, JPanel)
* **Data Persistence:** Flat text files (`.txt`) handled via Java I/O streams.
* **Logic:** Custom "Array" classes (`Arreglo...`) to manage object collections and business logic.
* **IDE:** Eclipse Mars JEE (Compatible with newer versions).

## 📂 Project Structure
The source code is organized into the following packages:

* `gui`: Contains the main forms (Main Menu, Sales Window, Reports).
* `gui_mantenimiento`: Interfaces for CRUD operations (Clients, Products, Sellers).
* `gui_login`: Login and User Registration windows.
* `entidad`: POJO classes representing the data models (`ClaseCliente`, `ClaseProducto`, etc.).
* `arreglos`: Business logic layer that manages object collections and file persistence.
* `img`: Graphic resources and icons used in the interface.

## 💻 Installation & Usage

1.  **Clone/Download:** Clone this repository to your local machine.
2.  **Import to Eclipse:**
    * Open Eclipse IDE.
    * Go to `File > Open Projects from File System...`.
    * Select the project folder.
3.  **Check Data Files:** Ensure that the `.txt` files (`Cliente.txt`, `Producto.txt`, etc.) are located in the project's root directory for data loading to work correctly.
4.  **Run:** * Navigate to `src/gui/GUI_MenuPrincipal.java` (or `GUI_Login.java` to start with authentication).
    * Right-click and select `Run As > Java Application`.

## ✒️ Author
**Gerard Guardales** <br>
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Gerard%20Guardales-0077B5?style=flat&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/gerard-g-a134b5284/)

<br>

> *Developed as part of an academic project focusing on Data Structures and Algorithms.*
