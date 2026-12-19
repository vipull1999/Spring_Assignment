# Movie Store with Hibernate

This is a simple console application. `Movie` is mapped to the MySQL `mov`
table. The program opens a Hibernate session, uses `persist()` to store one
movie, and prints all movies from the table.

## Run

Set the MySQL credentials in PowerShell without saving them in the project:

```powershell
$env:MYSQL_USER = "your-mysql-user"
$env:MYSQL_PASSWORD = "your-mysql-password"
mvn spring-boot:run
```

By default, the connection is `jdbc:mysql://localhost:3306/movie`. On startup,
the app saves the sample movie and then prints the rows from `mov`.

Verify directly in MySQL:

```sql
USE movie;
SELECT mid, mname, director FROM mov;
```
