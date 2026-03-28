# 🍽️ Recipedia

A desktop recipe management application built with **Java Swing** and **MySQL**, developed as part of the Object-Oriented Programming II course at King Faisal University.

---

## Features

- **Add recipes** with name, category, preparation time, instructions, and an image
- **Edit and delete** existing recipes
- **Manage ingredients** with amounts and units per recipe
- **Browse recipes** through a dynamic table view that updates in real time
- **Filter by category** (Breakfast, Lunch, Dinner, Dessert, Snacks)
- Clean GUI built with Java Swing using `JTable`, `JTabbedPane`, modal dialogs, and custom layout managers

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java |
| GUI | Java Swing (JTable, JTabbedPane, BoxLayout, GridBagLayout) |
| Database | MySQL |
| DB Connectivity | JDBC with PreparedStatements |
| IDE | NetBeans |

---

## Database Schema

The app uses a normalized relational schema with 4 tables:

```
category        recipe              ingredient       recipe_ingredient
-----------     ---------------     ------------     -----------------
category_id     recipe_id           ingredient_id    recipe_id (FK)
category_name   name                ingredient_name  ingredient_id (FK)
                category_id (FK)                     amount
                prep_time                            unit
                image_path
                instructions
```

The full schema is in [`database/recipedia_schema.sql`](database/recipedia_schema.sql).

---

## Setup & Run

### Prerequisites
- Java JDK 8 or above
- MySQL Server
- NetBeans IDE

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/ranaalsubaie/recipedia.git
   cd recipedia
   ```

2. **Set up the database**
   ```bash
   mysql -u root -p < database/recipedia_schema.sql
   ```

3. **Configure the database connection**

   Open `src/recipediaa/DatabaseManager.java` and update the connection details:
   ```java
   private static final String URL  = "jdbc:mysql://localhost:3306/ReciPediaa";
   private static final String USER = "root";
   private static final String PASS = "your_password_here";
   ```

4. **Open in NetBeans** → Clean and Build → Run

---

## Project Structure

```
recipedia/
├── src/
│   └── recipediaa/
│       ├── DatabaseManager.java   # All DB queries (CRUD)
│       ├── Recipe.java            # Recipe model
│       └── ...                    # GUI forms and panels
├── database/
│   └── recipedia_schema.sql       # Full database schema
└── README.md
```

---

## Course Context

Developed for the **Object-Oriented Programming II** course at King Faisal University, College of Computer Sciences & Information Technology.

**Concepts applied:** JDBC, PreparedStatements, MVC-style separation, custom TableModel, relational database design, normalization, foreign key constraints, Java Swing layout managers.
