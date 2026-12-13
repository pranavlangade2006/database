CREATE DATABASE IF NOT EXISTS database;
USE database;
CREATE TABLE  student(
    id INT PRIMARY KEY,
    name VARCHAR(25) NOT NULL,
    age INT NOT NULL,
);
INSERT INTO student VALUES
    values (1,"A",21),
            (2,"B",22),
            (3,"C",21);    
