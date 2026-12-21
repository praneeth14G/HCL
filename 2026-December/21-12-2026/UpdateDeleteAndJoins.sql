-- CREATE DATABASE food_del_db

-- USE food_del_db

-- CREATE TABLE customers (

-- customer_id INT AUTO_INCREMENT PRIMARY KEY,
-- cusotmer_name VARCHAR(100) NOT NULL,
-- phone VARCHAR(15) NOT NULL,
-- city VARCHAR(50) NOT NULL


-- );

-- CREATE TABLE menu_items(
-- item_id INT AUTO_INCREMENT PRIMARY KEY,
-- restaurant_id INT NOT NULL,
-- item_name VARCHAR(100) NOT NULL,
-- price DECIMAL(10,2) NOT NULL


-- );

-- CREATE TABLE restaurants(

-- restaurant_id INT AUTO_INCREMENT PRIMARY KEY,
-- RESTURANT_NAME VARCHAR(100) NOT NULL,
-- city VARCHAR(50) NOT NULL

-- )

-- CREATE TABLE orders(
-- order_id INT AUTO_INCREMENT PRIMARY KEY,
-- customer_id INT NOT NULL,
-- restaurant_id INT NOT NULL,
-- order_date DATE NOT NULL,
-- status VARCHAR(30) NOT NULL,
-- total_amount DECIMAL(10,2) NOT NULL,

-- CONSTRAINT fk_orders_customer
-- FOREIGN KEY (customer_id)
-- REFERENCES customers(customer_id),

-- CONSTRAINT fk_orders_restaurant
-- FOREIGN KEY (restaurant_id)
-- REFERENCES restaurants(restaurant_id)

-- );

-- CREATE TABLE order_items (

-- order_id INT NOT NULL,
-- item_id INT NOT NULL,
-- qunatity INT NOT NULL,

-- PRIMARY KEY(order_id,item_id),

-- CONSTRAINT fk_orderitems_order
-- FOREIGN KEY (order_id)
-- REFERENCES orders(order_id),

-- CONSTRAINT fk_orderotems_item
-- FOREIGN KEY (item_id)
-- REFERENCES menu_items(item_id)


-- );


-- CREATE TABLE payments(

-- payement_id INT AUTO_INCREMENT PRIMARY KEY,
-- order_id INT NOT NULL UNIQUE,
-- payment_method VARCHAR(40) NOT NULL,
-- payment_status VARCHAR(40) NOT NULL,
-- amount DECIMAL(10,2) NOT NULL,


-- CONSTRAINT fk_payments_order
-- FOREIGN KEY (order_id)
-- REFERENCES orders(order_id)

-- );

USE food_del_db;


-- INSERT INTO customers(cusotmer_name,phone,city)
-- VALUES ('prudhvi','9182063355','patai'),
-- ('raghu','9182063355','patai');

-- SELECT *
-- FROM customers
-- WHERE city IN('patai','pune','earth515')

-- SELECT *
-- FROM customers
-- WHERE city NOT IN('patai','pune','earth515')

-- SELECT *
-- FROM menu_items
-- WHERE price BETWEEN  100 AND 500;

-- SELECT *
-- FROM customers
-- WHERE city IN('patai','pune','earth515')

-- SELECT *
-- FROM menu_items
-- WHERE item_name LIKE '%65%'

-- SELECT *
-- FROM menu_items
-- WHERE item_name LIKE '_e%'

-- UPDATE % DELETE

-- UPDATE customers
-- SET phone = '100'
-- WHERE customer_id = 20

-- DELETE FROM menu_items
-- WHERE item_id = 1

-- SELECT * FROM menu_items

-- TRUNCATE TABLE customers;

-- DROP TABLE customers;

-- A & B TABLE JOINS

-- SELECT
-- c.customer_name,
-- o.order_id,
-- o.order_date,
-- o.total_amount
-- FROM cutomers c
-- INNER JOIN orders o
-- ON c.customer_id = o.customer_id

-- A ,B & C JOINS
-- SELECT
-- c.customer_name,
-- o.order_id,
-- o.order_date,
-- r.restaurant_name,
-- o.total_amount
-- FROM cutomers c
-- INNER JOIN orders o
-- ON c.customer_id = o.customer_id
-- INNER JOIN restaurant r
--  ON o.restaurant_id = r.restaurant_id

-- left join
SELECT
 c.cusotmer_names,
 o.order_id,
 o.total_amount
 FROM customers c
 LEFT JOIN orders o
 ON c.customer_id = o.customer_id

UNION ALL

 -- Right join
 SELECT
 c.customer_id,
 c.customer_name,
 o.order_id
FROM customers c
RIGHT JOIN orders o
ON c.customer_id = o.customer_id;
