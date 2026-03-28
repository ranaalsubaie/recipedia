-- ===========================================
--  Recipedia Database Schema
--  Database: ReciPediaa
-- ===========================================

CREATE DATABASE IF NOT EXISTS ReciPediaa;
USE ReciPediaa;

-- -------------------------------------------
-- Table: category
-- -------------------------------------------
CREATE TABLE category (
    category_id   INT          NOT NULL AUTO_INCREMENT,
    category_name VARCHAR(100) NOT NULL,
    PRIMARY KEY (category_id)
);

-- -------------------------------------------
-- Table: recipe
-- -------------------------------------------
CREATE TABLE recipe (
    recipe_id    INT          NOT NULL AUTO_INCREMENT,
    name         VARCHAR(255) NOT NULL,
    category_id  INT,
    prep_time    VARCHAR(50),
    image_path   VARCHAR(500),
    instructions TEXT,
    PRIMARY KEY (recipe_id),
    FOREIGN KEY (category_id) REFERENCES category(category_id)
        ON DELETE SET NULL
);

-- -------------------------------------------
-- Table: ingredient
-- -------------------------------------------
CREATE TABLE ingredient (
    ingredient_id   INT          NOT NULL AUTO_INCREMENT,
    ingredient_name VARCHAR(255) NOT NULL,
    PRIMARY KEY (ingredient_id)
);

-- -------------------------------------------
-- Table: recipe_ingredient  (junction table)
-- -------------------------------------------
CREATE TABLE recipe_ingredient (
    recipe_id     INT,
    ingredient_id INT,
    amount        VARCHAR(50),
    unit          VARCHAR(50),
    PRIMARY KEY (recipe_id, ingredient_id),
    FOREIGN KEY (recipe_id)     REFERENCES recipe(recipe_id)     ON DELETE CASCADE,
    FOREIGN KEY (ingredient_id) REFERENCES ingredient(ingredient_id) ON DELETE CASCADE
);

-- -------------------------------------------
-- Sample data
-- -------------------------------------------
INSERT INTO category (category_name) VALUES
    ('Breakfast'),
    ('Lunch'),
    ('Dinner'),
    ('Dessert'),
    ('Snacks');
