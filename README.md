# Medical Cabinet

A desktop application to manage the patients of a medical office, built with **Java Swing**, **JDBC** and **MySQL** in an **MVC** architecture.
![Patient list](screenshots/list.png)

## Why this project

I built this TP to practise what I had understood in Java by putting it all into one working application. I chose MVC on purpose: my next chapter is **Java EE (JEE)**, and I wanted to get used to separating responsibilities before moving to the web.

## Features

- List all patients in a table
- Add, modify and delete a patient (with a confirmation before deleting)
- Search by first name or last name
- Input validation: required fields, birth date not in the future, phone and email format
- Clear messages when something goes wrong

## Architecture

```
View  <->  Controller  ->  Service  ->  DAO  ->  MySQL
```

| Package | Role |
|---|---|
| `view` | Swing screens. They display and collect data. |
| `controller` | Listens to the view's buttons and decides what happens. |
| `service` | Validates and cleans the data. |
| `dao` | Runs the SQL queries. |
| `model` | The `Patient` object passed between the layers. |
| `database` | Opens the connection. |
| `exception` | `ValidationException`, for invalid input. |

## What I learnt

- **MVC and layers:** each class has one job, so I know where to look when something breaks.
- **Linking controller and view:** the hardest part for me. The view exposes its components with getters, the controller adds the listeners, then tells the view what to show.
- **CardLayout:** switching between the list and the form inside one window.
- **Regex:** checking the format of phone numbers and emails with `Pattern` and `Matcher`.
- **JDBC:** `PreparedStatement` against SQL injection, and try-with-resources to close connections.
- **Exceptions:** my own `ValidationException`, separate from `SQLException`.
- **JTable:** filling a `DefaultTableModel` and keeping the cells read-only.
- **Events:** lambdas as listeners, and starting the interface with `SwingUtilities.invokeLater`.

This project took me a lot of time, and it taught me many things that were new to me.

## Getting started

**Requirements:** JDK 25, MySQL, and [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) (I used 26.10.0).

1. Clone the repository.
   ```bash
   git clone https://github.com/nora-elayane/MedicalCabinet.git
   ```
2. Create the database and the table.
   ```bash
   mysql -u root -p < database/schema.sql
   ```
3. Open the project in IntelliJ IDEA and add the Connector/J `.jar` as a library (*File > Project Structure > Libraries*).
4. If your MySQL account has a password, set the environment variable `DB_PASSWORD` in the Run configuration. `DB_USER` defaults to `root`.
5. Run `Main.java`.

## Next steps

- Rebuild this application as a web app with Servlets and JSP
- Search when pressing Enter
- Run database calls in the background with `SwingWorker`
