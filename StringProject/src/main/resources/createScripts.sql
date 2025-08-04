CREATE DATABASE springjdbc;

USE springjdbc;

CREATE TABLE product (
    product_code INT PRIMARY KEY,
    product_name VARCHAR(50),
    product_category VARCHAR(50),
    product_description VARCHAR(100),
    product_price DOUBLE
);

INSERT INTO product VALUES (1002, 'LEDTV', 'electronics', 'TV', 45000.0);
INSERT INTO product VALUES (2001, 'Washing Machine', 'home_appliance', 'Fully automatic', 32000.0);
INSERT INTO product VALUES (3005, 'Laptop', 'electronics', '15-inch screen', 60000.0);