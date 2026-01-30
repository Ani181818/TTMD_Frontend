# TTMD Frontend – Demo Data & Backend Seed

## Demo login credentials

Use these in the **Login** page (or use the "Admin", "PM", "Employee" buttons to fill the form):

| Role     | User ID | Password  |
|----------|---------|-----------|
| Admin    | `admin` | `admin123` |
| PM       | `pm1`   | `pm123`    |
| Employee | `emp1`  | `emp123`   |

**Note:** The backend must have these users in the database with **BCrypt-hashed** passwords. If you use different IDs or passwords, create the users via the **Users** page (Admin) or seed the DB as below.

---

## Backend seed (Oracle)

Seed at least one user per role so you can log in and test:

1. **BCrypt hash the passwords** (e.g. use an online BCrypt generator or a small Java/main method with `BCryptPasswordEncoder.encode("admin123")`).

2. **Insert into `TTMD_Users`** (column names as in your DB, e.g. `userid`, `name`, `role`, `password`):

```sql
-- Example (replace <BCRYPT_HASH> with actual BCrypt hash for the password)
INSERT INTO TTMD_Users (userid, name, role, password) VALUES ('admin', 'Admin User', 'ADMIN', '<BCRYPT_HASH_admin123>');
INSERT INTO TTMD_Users (userid, name, role, password) VALUES ('pm1', 'Project Manager One', 'PM', '<BCRYPT_HASH_pm123>');
INSERT INTO TTMD_Users (userid, name, role, password) VALUES ('emp1', 'Employee One', 'EMPLOYEE', '<BCRYPT_HASH_emp123>');
```

3. **Optional – demo project and tasks**

- Create a project (e.g. via Admin in the app or directly in DB).
- As PM, create tasks and assign some to `emp1` so the Employee can see them under **My Tasks** and update status.

---

## API base URL

- **Development:** `http://localhost:8080/api` (see `src/environments/environment.ts`).
- **Production:** `/api` (see `src/environments/environment.prod.ts`).

Ensure the Spring Boot backend is running on port **8080** and CORS allows `http://localhost:4200`.
