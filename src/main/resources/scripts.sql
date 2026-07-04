SELECT * FROM employee;
SELECT * FROM employee WHERE salary > 1500;
DELETE FROM employee WHERE birthday < DATE_SUB(CURDATE(), INTERVAL 70 YEAR);
UPDATE employee SET salary = 1500  WHERE salary < 1500;
