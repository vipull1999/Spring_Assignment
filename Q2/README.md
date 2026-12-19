# Movie Store with Spring ORM

This is a simple Spring ORM application. `MovieDao` uses `HibernateTemplate`
for database operations on the `mov` table. The project has basic CRUD APIs.

## Run

Set the MySQL credentials in PowerShell without saving them in the project:

```powershell
$env:MYSQL_USER = "your-mysql-user"
$env:MYSQL_PASSWORD = "your-mysql-password"
mvn spring-boot:run
```

By default, the connection is `jdbc:mysql://localhost:3306/movie` and the app
runs on port `8081`.

## APIs

- `POST /movies/add`
- `GET /movies/get`
- `GET /movies/{id}`
- `PUT /movies/update/{id}`
- `DELETE /movies/delete/{id}`

Verify directly in MySQL:

```sql
USE movie;
SELECT mid, mname, director FROM mov;
```
