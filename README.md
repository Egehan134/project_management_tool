# **Project Management Tool**

This is a simple web-based project and task management application developed using Spring Boot. It allows users to create projects, add tasks to these projects, and manage them effectively.

This application was created for the purpose of learning and practicing modern Java web development technologies.

## **Features**

* **Project Management:** Create new projects, list all projects, and delete existing ones.  
* **Task Management:** Add project-specific tasks, list them, and delete them.  
* **Dynamic UI:** A dynamic and interactive user interface rendered server-side using Thymeleaf.  
* **Responsive Design:** A responsive interface compatible with mobile and desktop devices, built with Bootstrap.  
* **In-Memory Database:** Quick start-up with the H2 in-memory database for ease of development.

## **Tech Stack & Dependencies**

This project utilizes a range of modern technologies to build a robust and efficient web application.

### **Backend**

* **Java 17**
* **Spring Boot:** The primary framework that provides a comprehensive platform for building stand-alone, production-grade Spring-based Applications.  
* **Spring MVC:** Used to build the web layer following the Model-View-Controller design pattern.  
* **Spring Data JPA:** Simplifies data access layers by reducing the amount of boilerplate code required to implement data access objects (DAOs).  
* **Hibernate:** The JPA provider used under the hood by Spring Data JPA for object-relational mapping (ORM).  
* **H2 Database:** An in-memory, lightweight database perfect for development and testing environments.  
* **Lombok:** A library used to reduce boilerplate code such as getters, setters, and constructors by using annotations.

### **Frontend**

* **Thymeleaf:** A server-side Java template engine for processing and creating HTML, XML, JavaScript, CSS, and text.  
* **HTML5:** The standard markup language for creating web pages.  
* **Bootstrap 4:** A popular CSS framework for developing responsive and mobile-first websites.

### **Build Tool**

* **Maven:** A powerful project management tool used for managing dependencies and building the project.

## **Application Preview**

<details>  
<summary>Click to see application screenshots</summary>  
 <p align="center">
    <img src="images/1.png" alt="1" width="400"/>
    <img src="images/2.png" alt="2" width="400"/>
    <img src="images/3.png" alt="3" width="400"/>
    <img src="images/4.png" alt="4" width="400"/>
    <img src="images/5.png" alt="5" width="400"/>
    <img src="images/6.png" alt="6" width="400"/>
    <img src="images/7.png" alt="7" width="400"/>
  </p>
</details>

<br>
Follow the steps below to run the project on your local machine.

### **Prerequisites**

* JDK 17 or higher  
* Apache Maven

### **Installation & Running**

1. **Clone the repository:**  
   git clone \[https://github.com/Egehan134/project-management-tool.git\](https://github.com/Egehan134/project-management-tool.git)

2. **Navigate to the project directory:**  
   cd your-repo-name

3. **Run the application using Maven:**  
   mvn spring-boot:run

4. **Access the application:**  
   * The application will be running at http://localhost:8080/ in your browser.  
5. **Access the H2 Database Console (Optional):**  
   * You can access the H2 console at http://localhost:8080/h2-console.  
   * Ensure you set the **JDBC URL** to jdbc:h2:mem:projedb before connecting.