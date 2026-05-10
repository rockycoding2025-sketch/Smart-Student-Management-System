from docx import Document
from docx.shared import Pt, RGBColor
from docx.enum.text import WD_ALIGN_PARAGRAPH

def add_heading(doc, text, level=1):
    heading = doc.add_heading(text, level=level)
    for run in heading.runs:
        run.font.color.rgb = RGBColor(41, 128, 185)

def add_paragraph(doc, text, bold_words=None):
    p = doc.add_paragraph()
    if not bold_words:
        p.add_run(text)
        return p
        
    # Simple bold formatting parser
    parts = text.split("**")
    for i, part in enumerate(parts):
        if i % 2 == 1:
            run = p.add_run(part)
            run.bold = True
        else:
            p.add_run(part)
    return p

def add_bullet(doc, text):
    p = doc.add_paragraph(style='List Bullet')
    parts = text.split("**")
    for i, part in enumerate(parts):
        if i % 2 == 1:
            run = p.add_run(part)
            run.bold = True
        else:
            p.add_run(part)

def add_code(doc, code):
    p = doc.add_paragraph(style='No Spacing')
    run = p.add_run(code)
    run.font.name = 'Courier New'
    run.font.size = Pt(9)
    run.font.color.rgb = RGBColor(40, 40, 40)
    p.paragraph_format.left_indent = Pt(20)
    doc.add_paragraph() # spacing

doc = Document()

# Title
title = doc.add_heading('Complete Project Documentation: Smart Student Management System', 0)
title.alignment = WD_ALIGN_PARAGRAPH.CENTER

add_heading(doc, '1. What the Project is About', 1)
add_paragraph(doc, "The **Smart Student Management System** is a robust, intermediate-level console-based Java application. It is designed to act as the backend for managing student records within an educational institution. It provides an administrator with a secure login to perform full CRUD (Create, Read, Update, Delete) operations on student data. Additionally, it automates business logic such as calculating final grades based on marks and determining attendance eligibility.")

add_heading(doc, '2. Why You Chose This Project', 1)
add_paragraph(doc, "This project was chosen specifically for **placement and interview preparation** for service-based MNCs like TCS, Infosys, Wipro, and Cognizant. It bridges the gap between learning basic Java syntax and understanding enterprise-level application architecture. Building this demonstrates to interviewers that you understand how to separate business logic from database logic, how to write secure SQL queries, and how to structure a backend application professionally.")

add_heading(doc, '3. Technologies, Tools, and Software Used', 1)
add_bullet(doc, "**Programming Language:** Core Java (JDK 11+) – Used for all application logic.")
add_bullet(doc, "**Database:** MySQL – Relational database used for permanent data storage.")
add_bullet(doc, "**API:** JDBC (Java Database Connectivity) – The official Java API used to communicate with MySQL.")
add_bullet(doc, "**Dependency Management:** Maven – Used via `pom.xml` to automatically download the MySQL JDBC driver.")
add_bullet(doc, "**IDE:** Visual Studio Code / IntelliJ IDEA / Eclipse.")

add_heading(doc, '4. Complete Workflow From Start to Finish', 1)
add_paragraph(doc, "1. **Startup:** The JVM starts the `Main.java` class.")
add_paragraph(doc, "2. **Authentication:** The console prompts for an Admin username and password. If incorrect 3 times, the system terminates.")
add_paragraph(doc, "3. **Menu Loop:** A `while` loop displays a 9-option interactive menu.")
add_paragraph(doc, "4. **Input Capture:** The `Scanner` class captures user input safely using `try-catch` blocks.")
add_paragraph(doc, "5. **Business Logic (Service):** When adding a student, raw inputs are sent to `StudentService.java` to calculate the exact Grade (A/B/C/D) and Attendance Status.")
add_paragraph(doc, "6. **Database Operation (DAO):** The calculated data is packaged into a `Student` object and sent to `StudentDAO.java`, which translates it into a SQL query.")
add_paragraph(doc, "7. **Persistence:** The query executes in MySQL, and the result is returned to the user in the console.")

add_heading(doc, '5. Every Feature and Functionality Implemented', 1)
add_bullet(doc, "**Admin Login:** Secure entry to prevent unauthorized data access.")
add_bullet(doc, "**Add Student:** Inserts a complete student record (ID, Name, Dept, Course, Marks, Attendance).")
add_bullet(doc, "**View All Students:** Fetches all records from MySQL and prints them in a formatted, aligned grid.")
add_bullet(doc, "**Search Student:** Dynamic search that accepts either a numeric ID or a string Name (`LIKE` query).")
add_bullet(doc, "**Update Student:** Modifies specific fields while retaining old data if the user leaves the input blank.")
add_bullet(doc, "**Delete Student:** Prompts for confirmation before permanently deleting a record via ID.")
add_bullet(doc, "**Sort by Marks:** Uses `ORDER BY DESC` in SQL to rank students.")
add_bullet(doc, "**Filter by Department:** Uses a `WHERE department LIKE ?` query to show specific branches.")
add_bullet(doc, "**View Top N Students:** Uses the `LIMIT` keyword in SQL to show the best performers.")

add_heading(doc, '6. Concepts Used in Each Part of the Project', 1)
add_bullet(doc, "**Encapsulation (OOPs):** The `Student.java` class uses private variables and public getters/setters to protect data integrity.")
add_bullet(doc, "**Exception Handling:** `try-catch` blocks catch `InputMismatchException` (if a user types letters instead of numbers) and `SQLException` (if the database crashes).")
add_bullet(doc, "**Try-with-Resources:** Automatically closes database connections and prevents memory leaks.")
add_bullet(doc, "**Data Structures:** `ResultSet` is used to store and iterate over rows returned from the database.")

add_heading(doc, '7. Purpose of Every File, Folder, and Module', 1)
add_paragraph(doc, "This project strictly follows the **MVC (Model-View-Controller)** and **DAO (Data Access Object)** design patterns:")
add_bullet(doc, "**`Main.java` (View & Controller):** Handles all user interaction, printing menus, and routing the user's choice to the correct DAO method.")
add_bullet(doc, "**`model/Student.java` (Model):** Represents a single row in the database table as a Java Object.")
add_bullet(doc, "**`database/DBConnection.java`:** A utility class dedicated entirely to loading the JDBC driver and establishing a pipeline to MySQL.")
add_bullet(doc, "**`dao/StudentDAO.java` (DAO Layer):** The only file in the project that contains SQL. It abstracts complex queries behind simple methods like `addStudent()`.")
add_bullet(doc, "**`service/StudentService.java` (Service Layer):** Contains the business rules. It validates inputs and calculates derived data (grades) so the DAO doesn't have to.")

add_heading(doc, '8. How the Backend and Frontend Are Connected', 1)
add_paragraph(doc, "Since this is a backend-focused project, there is no HTML/React frontend. The **Command Prompt (Console)** acts as the frontend interface. The connection happens through the `Scanner` class. The data flows backward and forward: Keyboard -> Scanner -> Service Logic -> DAO Layer -> MySQL Database.")

add_heading(doc, '9. Database Design and Data Management', 1)
add_paragraph(doc, "The data is stored permanently on the hard drive using MySQL. The schema consists of one main table:")
add_code(doc, "CREATE TABLE students (\n    id INT PRIMARY KEY,\n    name VARCHAR(100) NOT NULL,\n    department VARCHAR(100) NOT NULL,\n    course VARCHAR(100) NOT NULL,\n    semester INT NOT NULL,\n    marks DOUBLE NOT NULL,\n    grade VARCHAR(5),\n    attendance DOUBLE NOT NULL,\n    attendance_status VARCHAR(20)\n);")

add_heading(doc, '10. APIs Used and How They Work', 1)
add_paragraph(doc, "No external web APIs (like REST/HTTP) were used. Instead, the project utilizes the internal **Java JDBC API** (`java.sql` package).")
add_bullet(doc, "**`DriverManager`:** The API manager that locates the MySQL driver and creates the connection.")
add_bullet(doc, "**`PreparedStatement`:** The API interface used to send pre-compiled SQL to the database safely.")

add_heading(doc, '11. Code Explanation with Proper Understanding', 1)
add_paragraph(doc, "Here is a breakdown of how data is securely inserted:")
add_code(doc, "public boolean addStudent(Student student) {\n    // 1. We use '?' placeholders to completely prevent SQL Injection attacks.\n    String query = \"INSERT INTO students (id, name, marks) VALUES (?, ?, ?)\";\n    \n    // 2. Try-with-resources safely closes the connection even if an error occurs.\n    try (Connection conn = DBConnection.getConnection();\n         PreparedStatement pstmt = conn.prepareStatement(query)) {\n         \n        // 3. We bind the Java variables to the '?' placeholders.\n        pstmt.setInt(1, student.getId());\n        pstmt.setString(2, student.getName());\n        pstmt.setDouble(3, student.getMarks());\n        \n        // 4. executeUpdate() runs the query. It returns 1 if a row was inserted.\n        int rowsAffected = pstmt.executeUpdate();\n        return rowsAffected > 0;\n        \n    } catch (SQLException e) {\n        return false;\n    }\n}")

add_heading(doc, '12. Challenges Faced During Development and Solutions', 1)
add_bullet(doc, "**Challenge 1: SQL Injection Risks.** If a user entered `' OR 1=1;` as their name, it could bypass security. **Solution:** We strictly used `PreparedStatement` which automatically sanitizes inputs.")
add_bullet(doc, "**Challenge 2: Database Outages Causing Crashes.** If the MySQL server was turned off, the program threw a `NullPointerException`. **Solution:** We added `if (conn == null) return;` checks to fail gracefully and return the user to the main menu instead of crashing.")
add_bullet(doc, "**Challenge 3: Scanner Input Buffer Issues.** Mixing `scanner.nextInt()` and `scanner.nextLine()` caused the console to skip lines. **Solution:** We added explicit `scanner.nextLine()` calls to consume the invisible newline characters.")

add_heading(doc, '13. Testing Process and Debugging Methods', 1)
add_paragraph(doc, "Testing was conducted using manual edge-case inputs:")
add_bullet(doc, "**Boundary Testing:** We inputted exact values like `90.0` or `89.9` to ensure the `calculateGrade()` logic assigned A or B correctly.")
add_bullet(doc, "**Error Injection:** We intentionally typed text when a numeric ID was requested to test the `InputMismatchException` catch block.")
add_bullet(doc, "**Debugging:** We printed `e.getMessage()` inside catch blocks to trace exact SQL syntax errors during development without showing messy stack traces to the end-user.")

add_heading(doc, '14. Deployment Process and Execution', 1)
add_paragraph(doc, "To deploy/execute this locally, the MySQL database is initialized using the `schema.sql` file. Then, the Java files are compiled using `javac` or an IDE like VS Code. Finally, the application is executed by launching the JVM with the MySQL connector included in the classpath (e.g., `java -cp \"lib/mysql-connector-j.jar;target\" Main`).")

add_heading(doc, '15. What I Should Learn From This Project', 1)
add_paragraph(doc, "**Technically:** You learn how to connect Java to a database, how to structure code professionally (DAO/MVC), and how to prevent memory leaks with Try-with-Resources.")
add_paragraph(doc, "**Practically:** You learn how data persists in real-world applications. Variables in memory disappear when the app closes; databases do not. This project teaches you the core foundation of all backend engineering.")

add_heading(doc, '16. Important Interview Questions From This Project', 1)
add_bullet(doc, "**Q: Why did you use PreparedStatement instead of Statement?** A: Because PreparedStatement protects the database from SQL Injection attacks and is faster for repeated queries because it pre-compiles the SQL.")
add_bullet(doc, "**Q: What is the DAO design pattern?** A: Data Access Object. It is a class solely responsible for communicating with the database, hiding the SQL queries from the rest of the application.")
add_bullet(doc, "**Q: How did you prevent memory leaks?** A: By using Try-with-resources. Before Java 7, we had to write `finally { conn.close(); }`, but now Java does it automatically.")
add_bullet(doc, "**Q: What are the 4 pillars of OOP and where did you use them?** A: Encapsulation (Student model class), Abstraction (hiding SQL in the DAO layer), Inheritance (inheriting from Exception class for errors), Polymorphism (overriding `toString()`).")

add_heading(doc, '17. Best Practices Followed', 1)
add_bullet(doc, "**Separation of Concerns:** Business logic (grades) is entirely separate from Database logic (SQL).")
add_bullet(doc, "**Graceful Degradation:** The app handles bad inputs and database failures without terminating unexpectedly.")
add_bullet(doc, "**Clean Code:** Variables and methods are named clearly (`calculateGrade`, `viewAllStudents`) so the code acts as its own documentation.")

add_heading(doc, '18. Future Improvements', 1)
add_bullet(doc, "**Graphical User Interface (GUI):** The project can be upgraded to use JavaFX or Swing for a visual desktop interface.")
add_bullet(doc, "**Data Export:** We could integrate Apache POI to export the student reports directly into an Excel (.xlsx) file.")
add_bullet(doc, "**Password Encryption:** The hardcoded admin password could be encrypted using BCrypt for enterprise-grade security.")

doc.save('Project_Documentation.docx')
print("Successfully generated Project_Documentation.docx")
