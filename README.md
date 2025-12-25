# Java JDBC with PostgreSQL

This repository demonstrates how to connect Java applications to a PostgreSQL database using **JDBC** and perform basic database operations.  
It covers **SELECT, INSERT, and DELETE** operations using different types of JDBC statements and explains how JDBC execution methods work.

---

## 🔗 PostgreSQL JDBC Driver

To connect Java with PostgreSQL, the PostgreSQL JDBC driver is required.

### Step 1: Download the Driver
Download the latest PostgreSQL JDBC driver:

postgresql-42.x.x.jar
---
### Step 2: Add Driver to IntelliJ
1. Open **IntelliJ IDEA**
2. Go to **File → Project Structure**
3. Select **Libraries**
4. Click **+ → Java**
5. Add `postgresql-42.x.x.jar`
6. Apply and close
---
## 🔄 Six Steps for JDBC Connection

1️⃣ Import the required JDBC packages.

2️⃣ Load and register the JDBC driver (Optional for modern JDBC).

3️⃣ Define the database URL, username, and password.

4️⃣ Establish a connection between the Java application and the database.

5️⃣ Create and execute SQL statements to interact with the database.

6️⃣ Process the result obtained from the database and close the connection.

--- 

## 🧠 JDBC Statement Types

JDBC provides three types of statements to execute SQL queries.

### 1️⃣ Statement
Used for static SQL queries without parameters.

✔ Simple to use  
✖ Not safe against SQL Injection  

---

### 2️⃣ PreparedStatement
Used for parameterized (dynamic) SQL queries.

✔ Prevents SQL Injection  
✔ Faster for repeated execution  
✔ Recommended for real-world applications  

---

### 3️⃣ CallableStatement
Used to execute stored procedures in the database.

✔ Useful for complex database logic  
✖ Requires stored procedures to be defined in the database  

---

## ⚙ JDBC Execute Methods

### executeQuery()
Used for SELECT statements.

- Returns a `ResultSet`
- Used when data needs to be fetched from the database

---

### executeUpdate()
Used for INSERT, UPDATE, and DELETE statements.

- Returns the number of rows affected
- Used when data is modified in the database

---

### execute()
Generic method used when the type of SQL operation is unknown.

- Returns `true` if a ResultSet is returned
- Returns `false` if an update count is returned  
⚠ `false` does not indicate failure

## ⚠ Important JDBC Points & Best Practices

- Always call `ResultSet.next()` before accessing data, as the cursor initially points before the first row.

- Failing to call `next()` will cause errors or incorrect data access.

- Use column names instead of column indexes to improve readability and avoid mistakes when table structure changes.
- Ensure Java data types match SQL column data types when retrieving values from ResultSet.
- Always close database connections to avoid memory leaks.

----
