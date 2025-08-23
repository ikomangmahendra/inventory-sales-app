
-- create a new database inventorydb
-- create query in database inventorydb

DROP SEQUENCE IF EXISTS public."sequence_generator";
DROP TABLE IF EXISTS public.customer;

-- create sequence generator
CREATE SEQUENCE IF NOT EXISTS public."sequence_generator"
    INCREMENT 50
    START 1000;


CREATE TABLE IF NOT EXISTS public.customer
(
    id integer NOT NULL,
    register_date date not null,
    customer_type character varying(20) not null,
    first_name character varying(100) not null,
    last_name character varying(100),
    primary_email character varying(100) not null,
    primary_phone character varying(15),
    status character varying(20) not null,
    CONSTRAINT customer_pkey PRIMARY KEY (id),
    CONSTRAINT ux_customer_email UNIQUE (primary_email),
    CONSTRAINT ux_customer_phone UNIQUE (primary_phone)
    );

INSERT INTO public.customer (id, register_date, customer_type, first_name, last_name, primary_email, primary_phone, status)
VALUES
    (1, '2023-01-15', 'PERSONAL', 'John', 'Doe', 'john.doe@example.com', '628123456789', 'ACTIVE'),
    (2, '2023-03-22', 'BUSINESS', 'Alice', 'Smith', 'alice.smith@bizmail.com', '628987654321', 'ACTIVE'),
    (3, '2023-05-10', 'CORPORATE', 'Michael', 'Johnson', 'm.johnson@corpco.com', '628112233445', 'IN_ACTIVE'),
    (4, '2023-07-08', 'PERSONAL', 'Emily', 'Davis', 'emily.davis@mail.com', '628998877665', 'SUSPENDED'),
    (5, '2023-09-19', 'BUSINESS', 'David', 'Brown', 'david.brown@businesshub.com', '628556677889', 'ACTIVE'),
    (6, '2023-10-25', 'CORPORATE', 'Sophia', 'Wilson', 'sophia.wilson@bigcorp.com', '628667788990', 'BLOCKED'),
    (7, '2024-01-03', 'PERSONAL', 'James', 'Taylor', 'james.taylor@mail.com', '628445566778', 'ACTIVE'),
    (8, '2024-02-18', 'BUSINESS', 'Olivia', 'Martinez', 'olivia.martinez@startup.com', '628334455667', 'CLOSED'),
    (9, '2024-04-12', 'CORPORATE', 'William', 'Anderson', 'will.anderson@enterprise.com', '628223344556', 'ACTIVE'),
    (10, '2024-06-05', 'PERSONAL', 'Isabella', 'Thomas', 'isabella.thomas@mail.com', '628112244335', 'IN_ACTIVE');
