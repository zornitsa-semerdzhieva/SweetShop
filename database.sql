CREATE DATABASE sweetshop;
GO

USE sweetshop;
GO

CREATE TABLE desserts (
    id INT NOT NULL PRIMARY KEY,
    [name] VARCHAR(50),
    category VARCHAR(50),
    price FLOAT,
    qty INT
);

INSERT INTO desserts (id, [name], category, price, qty)
VALUES
    (1, 'Red Velvet', 'Cake', 6.50, 12),
    (2, 'Tiramisu', 'Cream', 5.80, 8),
    (3, 'Garash', 'Cake', 7.20, 10),
    (4, 'Chocolate Chip', 'Cookie', 2.50, 25),
    (5, 'Vanilla', 'Eclair', 3.80, 15),
    (6, 'Blueberry', 'Cheesecake', 6.00, 9),
    (7, 'Raffaello', 'Cake', 6.80, 6),
    (8, 'Pistachio', 'Macaron', 2.80, 20);

SELECT * FROM desserts;