# Product Management & Order Processing System

A college-assignment starter implementation using Java 17, Spring Boot 3.4.2, Spring Data JPA, Hibernate, MySQL and a small HTML/CSS/JavaScript page. Lombok is deliberately not used, so IDE annotation-processing setup is not required.

## Requirements
- JDK 17 or later
- MySQL Server 8+
- Maven (or use the included Maven Wrapper if you add one; otherwise Maven must be installed)
- VS Code with Extension Pack for Java (or Eclipse/IntelliJ)

## 1. Configure MySQL
Start MySQL. Open MySQL Workbench and run:
```sql
CREATE DATABASE product_management_db;
```
In the VS Code PowerShell terminal, set your MySQL password for this terminal session (replace the example):
```powershell
$env:DB_PASSWORD="your_mysql_password"
```
If your MySQL username is not `root`, change `spring.datasource.username` in `application.properties`. The password is read from an environment variable, so you do not need to put your real password in a file that may be uploaded to GitHub.

Hibernate creates/updates the tables when the application starts.

## 2. Run the project
Open the folder that contains `pom.xml` in VS Code. Open Terminal > New Terminal and run:
```bash
mvn spring-boot:run
```
On first startup, the application inserts sample categories, products and stock automatically. Wait until the console says the application has started. Then open:
http://localhost:8080

If `mvn` is not recognized, install Maven and add its `bin` folder to PATH, or import the project as an existing Maven project in your IDE.

## 3. Demo login accounts
The demo accounts use HTTP Basic authentication:
| Role | Username | Password |
|---|---|---|
| USER | user | user123 |
| ADMIN | admin | admin123 |
| SUPER ADMIN | superadmin | super123 |

These are in-memory demonstration accounts. This is suitable for a local assignment demo only; production applications should store users and hashed passwords in the database.

## 4. Add sample data
Use the built-in browser page to view sample products, add items to your cart and place an order. Sample categories, products and stock are inserted automatically on the first run. Example administrative API requests are in `sample-requests.http`; you can run them with the VS Code REST Client extension if needed. You do not need Postman.

## API list
- `GET /api/products` – list enabled products (public)
- `POST /api/products` – add product (ADMIN/SUPER ADMIN)
- `PUT /api/products/{id}` – update product (ADMIN/SUPER ADMIN)
- `DELETE /api/products/{id}` – delete product (ADMIN/SUPER ADMIN)
- `GET /api/categories` – list categories (public)
- `POST /api/categories` – create category (SUPER ADMIN)
- `PUT /api/inventory/{productId}` – set inventory (ADMIN/SUPER ADMIN)
- `GET /api/cart` – view signed-in user's cart
- `POST /api/cart` – add `{ "productId": 1, "quantity": 2 }`
- `DELETE /api/cart/{id}` – remove cart item
- `GET /api/addresses` / `POST /api/addresses` – manage addresses
- `POST /api/checkout` – validate stock, create order and reduce inventory in one transaction
- `GET /api/orders` – signed-in user's orders
- `GET /api/admin/orders` – all orders (ADMIN/SUPER ADMIN)

## Important implementation notes
- Checkout validates every cart line before changing stock. If any line has insufficient stock, the transaction fails and no inventory is reduced.
- Core layers are separated into model, repository, service, controller and exception packages.
- Validation annotations and a global exception handler are included.
- The assignment lists users, roles, order_items and cart_items as tables. This starter focuses on the required user-facing flows and uses Spring Security's in-memory demo accounts; it does not yet persist user/role records or order-line snapshots. Extend those before treating it as a complete production-style implementation.

## GitHub upload (after it runs locally)
1. Sign in at https://github.com and click **New repository**.
2. Name it `ProductManagementOrderSystem`; choose Public or Private; do not initialize it with a README because this folder already has one.
3. In VS Code open the project root (the folder containing `pom.xml`).
4. Open Terminal > New Terminal and run:
```bash
git init
git add .
git commit -m "Initial product management system"
git branch -M main
git remote add origin https://github.com/YOUR-GITHUB-USERNAME/ProductManagementOrderSystem.git
git push -u origin main
```
Replace `YOUR-GITHUB-USERNAME` with your actual GitHub username and use the repository URL shown by GitHub. If Git asks you to sign in, complete the browser sign-in prompt.
5. Refresh the GitHub repository page; your project files should appear.

The MySQL password is supplied through the `DB_PASSWORD` environment variable and is not stored in the project files. Do not paste passwords into source code or commit secret files.
