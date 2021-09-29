CREATE TABLE employees
( employee_id NUMBER(6) PRIMARY KEY
    , first_name VARCHAR2(20) NOT NULL
    , last_name VARCHAR2(25) NOT NULL
    , email VARCHAR2(25)
    , phone_number VARCHAR2(20)
    , hire_date DATE
    , salary NUMBER(8,2)
    , manager_id NUMBER(6)
    , department_id NUMBER(4)
) ;