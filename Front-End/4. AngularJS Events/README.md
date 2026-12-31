# 4. AngularJS Events

## Files Created
1. [schema.sql](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/4.%20AngularJS%20Events/schema.sql), [fetch_students.php](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/4.%20AngularJS%20Events/fetch_students.php), & [mysql_fetch.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/4.%20AngularJS%20Events/mysql_fetch.html) — Fetches rows from a MySQL `students` table via a PHP JSON endpoint using AngularJS `$http.get()` (includes a sample data fallback when no PHP/MySQL server is running).
2. [dom_directives.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/4.%20AngularJS%20Events/dom_directives.html) — Demonstrates `ng-show`, `ng-hide`, and `ng-disabled`.
3. [events_demo.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/4.%20AngularJS%20Events/events_demo.html) — Demonstrates `ng-click`, `ng-mousemove`, and passing the `$event` object.

---

## Conceptual & "Things to know" Answers

### What is DOM (Document Object Model)?
The **DOM (Document Object Model)** is a tree-structured, programming interface for HTML and XML documents. Browsers parse HTML into a tree of node objects (`document`, elements, attributes, text), allowing JavaScript and AngularJS to dynamically read, update, show/hide, or style page content.

### 1. What is MySQL?
**MySQL** is a widely used open-source **Relational Database Management System (RDBMS)** that stores data in structured tables of rows and columns and uses **SQL (Structured Query Language)** to query, insert, update, and manage data. Because AngularJS runs in the browser, it communicates with MySQL through a server-side API (such as PHP, Node.js, or Java) using `$http`.

### 2. What is an event?
An **event** is an action or occurrence detected by the browser—such as a mouse click (`click`), mouse movement (`mousemove`), key press (`keydown`), or form submission (`submit`)—that a program can listen for and respond to using event handlers (e.g., `ng-click`, `ng-mousemove`).
