CREATE DATABASE IF NOT EXISTS computec_db;

CREATE USER IF NOT EXISTS 'computec_user' @'localhost' IDENTIFIED BY 'computec_pass';

GRANT ALL PRIVILEGES ON computec_db.* TO 'computec_user'@'localhost';

FLUSH PRIVILEGES;

USE computec_db;

-- Client 
CREATE TABLE client (
    client_id INT AUTO_INCREMENT PRIMARY KEY,
    rut VARCHAR(11) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    city VARCHAR(100) NOT NULL,
    address VARCHAR(200) NOT NULL
);

-- Equipment table (superclass)
CREATE TABLE equipment (
    equip_id INT AUTO_INCREMENT PRIMARY KEY,
    brand VARCHAR(50) NOT NULL,
    model VARCHAR(50) NOT NULL,
    description TEXT NOT NULL,
    cpu VARCHAR(100) NOT NULL,
    storage_mb INT UNSIGNED NOT NULL,
    ram_gb INT UNSIGNED NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    stock_quantity INT UNSIGNED NOT NULL
);

-- Desktop table (subclass)
CREATE TABLE desktop (
    equip_id INT PRIMARY KEY,
    psu_watts INT UNSIGNED NOT NULL,
    motherboard_form VARCHAR(30) NOT NULL,
    CONSTRAINT FK_DESKTOP_EQUIPMENT FOREIGN KEY (equip_id) REFERENCES equipment(equip_id) ON DELETE CASCADE
);

-- Laptop table (subclass)
CREATE TABLE laptop (
    equip_id INT PRIMARY KEY,
    screen_size DECIMAL(4, 1) NOT NULL,
    touch_screen BOOLEAN NOT NULL,
    usb_port INT UNSIGNED NOT NULL,
    CONSTRAINT FK_LAPTOP_EQUIPMENT FOREIGN KEY (equip_id) REFERENCES equipment(equip_id) ON DELETE CASCADE
);

-- Sale table
CREATE TABLE sale (
    sale_id INT AUTO_INCREMENT PRIMARY KEY,
    client_id INT NOT NULL,
    product_id INT NOT NULL,
    sale_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    total_amount DECIMAL(10, 2) NOT NULL,
    discount_type VARCHAR(20) DEFAULT 'NONE',
    discount_amount DECIMAL(10,2) DEFAULT 0.00,
    CONSTRAINT FK_SALE_CLIENT 
        FOREIGN KEY (client_id) 
        REFERENCES client(client_id) 
        ON DELETE RESTRICT,
    CONSTRAINT FK_SALE_PRODUCT 
        FOREIGN KEY (product_id) 
        REFERENCES equipment(equip_id) 
        ON DELETE RESTRICT
);

--Client crud:

-- get all clients

DELIMITER $$

CREATE PROCEDURE get_all_clients()
BEGIN
    SELECT 
        client_id,
        name,
        last_name,
        rut,
        email,
        phone,
        city,
        address
    FROM client;
END $$

DELIMITER ;

-- Create

DELIMITER $$

CREATE PROCEDURE sp_client_create(
    IN p_rut VARCHAR(11),
    IN p_name VARCHAR(100),
    IN p_last_name VARCHAR(100),
    IN p_email VARCHAR(100),
    IN p_phone VARCHAR(20),
    IN p_city VARCHAR(100),
    IN p_address VARCHAR(200)
)
BEGIN
    INSERT INTO client (rut, name, last_name, email, phone, city, address)
    VALUES (p_rut, p_name, p_last_name, p_email, p_phone, p_city, p_address);
END $$

DELIMITER ;

-- Read
DELIMITER $$

CREATE PROCEDURE sp_client_read(IN p_client_id INT)
BEGIN
    SELECT * FROM client WHERE client_id = p_client_id;
END $$

DELIMITER ;

--read by rut

DELIMITER $$
CREATE PROCEDURE sp_client_read_by_rut(IN p_rut VARCHAR(11))
BEGIN
    SELECT 
        client_id,
        rut,
        name,
        last_name,
        email,
        phone,
        city,
        address
    FROM client
    WHERE rut = p_rut;
END $$

DELIMITER ;

-- Update
DELIMITER $$

CREATE PROCEDURE sp_client_update(
    IN p_client_id INT,
    IN p_rut VARCHAR(11),
    IN p_name VARCHAR(100),
    IN p_last_name VARCHAR(100),
    IN p_email VARCHAR(100),
    IN p_phone VARCHAR(20),
    IN p_city VARCHAR(100),
    IN p_address VARCHAR(200)
)
BEGIN
    UPDATE client
    SET rut = p_rut,
        name = p_name,
        last_name = p_last_name,
        email = p_email,
        phone = p_phone,
        city = p_city,
        address = p_address
    WHERE client_id = p_client_id;
END $$

DELIMITER ;

-- Delete
DELIMITER $$

CREATE PROCEDURE sp_client_delete(IN p_client_id INT)
BEGIN
    DELETE FROM client WHERE client_id = p_client_id;
END $$

DELIMITER ;


-- sale crud

-- Get All sales

DELIMITER $$
CREATE PROCEDURE sp_sales_read_all()
BEGIN
    SELECT 
        s.sale_id,
        s.client_id,
        s.product_id,
        s.sale_date,
        s.total_amount,
        s.discount_type,
        s.discount_amount
    FROM sale s
    ORDER BY s.sale_date DESC;
END $$
DELIMITER ;

-- Create
DELIMITER $$
CREATE PROCEDURE sp_sale_create(
    IN p_client_id INT,
    IN p_product_id INT,
    IN p_total_amount DECIMAL(10,2),
    IN p_discount_type VARCHAR(20),
    IN p_discount_amount DECIMAL(10,2)
)
BEGIN
    INSERT INTO sale (client_id, product_id, total_amount, discount_type, discount_amount)
    VALUES (p_client_id, p_product_id, p_total_amount, p_discount_type, p_discount_amount);
END $$
DELIMITER ;

-- Read
DELIMITER $$
CREATE PROCEDURE sp_sale_read(IN p_sale_id INT)
BEGIN
    SELECT 
        sale_id,
        client_id,
        product_id,
        sale_date,
        total_amount,
        discount_type,
        discount_amount
    FROM sale
    WHERE sale_id = p_sale_id;
END $$
DELIMITER ;

-- Update
DELIMITER $$
CREATE PROCEDURE sp_sale_update(
    IN p_sale_id INT,
    IN p_client_id INT,
    IN p_product_id INT,
    IN p_total_amount DECIMAL(10,2),
    IN p_discount_type VARCHAR(20),
    IN p_discount_amount DECIMAL(10,2)
)
BEGIN
    UPDATE sale
    SET client_id = p_client_id,
        product_id = p_product_id,
        total_amount = p_total_amount,
        discount_type = p_discount_type,
        discount_amount = p_discount_amount
    WHERE sale_id = p_sale_id;
END $$
DELIMITER ;

-- Delete
DELIMITER $$
CREATE PROCEDURE sp_sale_delete(IN p_sale_id INT)
BEGIN
    DELETE FROM sale WHERE sale_id = p_sale_id;
END $$

DELIMITER ;

-- equipment crud:

-- get all equipment
DELIMITER $$
CREATE PROCEDURE get_all_equipment()
BEGIN
    SELECT 
        e.equip_id,
        e.brand,
        e.model,
        e.description,
        e.cpu,
        e.storage_mb,
        e.ram_gb,
        e.price,
        e.stock_quantity,
        -- Desktop-specific columns
        d.psu_watts,
        d.motherboard_form,
        -- Laptop-specific columns
        l.screen_size,
        l.touch_screen,
        l.usb_port,
        -- Equipment type
        CASE 
            WHEN d.equip_id IS NOT NULL THEN 'Desktop'
            WHEN l.equip_id IS NOT NULL THEN 'Laptop'
            ELSE 'Unknown'
        END AS equipment_type
    FROM equipment e
    LEFT JOIN desktop d ON e.equip_id = d.equip_id
    LEFT JOIN laptop l ON e.equip_id = l.equip_id;
END $$

DELIMITER ;

--create desktop equipment
DELIMITER $$

CREATE PROCEDURE sp_desktop_create(
    IN p_brand VARCHAR(50),
    IN p_model VARCHAR(50),
    IN p_description TEXT,
    IN p_cpu VARCHAR(100),
    IN p_storage_mb INT,
    IN p_ram_gb INT,
    IN p_price DECIMAL(10,2),
    IN p_stock_quantity INT,
    IN p_psu_watts INT,
    IN p_motherboard_form VARCHAR(30)
)
BEGIN
    DECLARE new_equip_id INT;

    INSERT INTO equipment (brand, model, description, cpu, storage_mb, ram_gb, price, stock_quantity)
    VALUES (p_brand, p_model, p_description, p_cpu, p_storage_mb, p_ram_gb, p_price, p_stock_quantity);

    SET new_equip_id = LAST_INSERT_ID();

    INSERT INTO desktop (equip_id, psu_watts, motherboard_form)
    VALUES (new_equip_id, p_psu_watts, p_motherboard_form);
END $$

DELIMITER ;

--create laptop equipment
DELIMITER $$

CREATE PROCEDURE sp_laptop_create(
    IN p_brand VARCHAR(50),
    IN p_model VARCHAR(50),
    IN p_description TEXT,
    IN p_cpu VARCHAR(100),
    IN p_storage_mb INT,
    IN p_ram_gb INT,
    IN p_price DECIMAL(10,2),
    IN p_stock_quantity INT,
    IN p_screen_size DECIMAL(4,1),
    IN p_touch_screen BOOLEAN,
    IN p_usb_port INT
)
BEGIN
    DECLARE new_equip_id INT;

    INSERT INTO equipment (brand, model, description, cpu, storage_mb, ram_gb, price, stock_quantity)
    VALUES (p_brand, p_model, p_description, p_cpu, p_storage_mb, p_ram_gb, p_price, p_stock_quantity);

    SET new_equip_id = LAST_INSERT_ID();

    INSERT INTO laptop (equip_id, screen_size, touch_screen, usb_port)
    VALUES (new_equip_id, p_screen_size, p_touch_screen, p_usb_port);
END $$

DELIMITER ;

--update desktop equipment
DELIMITER $$

CREATE PROCEDURE sp_desktop_update(
    IN p_equip_id INT,
    IN p_brand VARCHAR(50),
    IN p_model VARCHAR(50),
    IN p_description TEXT,
    IN p_cpu VARCHAR(100),
    IN p_storage_mb INT,
    IN p_ram_gb INT,
    IN p_price DECIMAL(10,2),
    IN p_stock_quantity INT,
    IN p_psu_watts INT,
    IN p_motherboard_form VARCHAR(30)
)
BEGIN
    UPDATE equipment
    SET brand = p_brand,
        model = p_model,
        description = p_description,
        cpu = p_cpu,
        storage_mb = p_storage_mb,
        ram_gb = p_ram_gb,
        price = p_price,
        stock_quantity = p_stock_quantity
    WHERE equip_id = p_equip_id;

    UPDATE desktop
    SET psu_watts = p_psu_watts,
        motherboard_form = p_motherboard_form
    WHERE equip_id = p_equip_id;
END $$

DELIMITER ;

--update laptop equipment
DELIMITER $$

CREATE PROCEDURE sp_laptop_update(
    IN p_equip_id INT,
    IN p_brand VARCHAR(50),
    IN p_model VARCHAR(50),
    IN p_description TEXT,
    IN p_cpu VARCHAR(100),
    IN p_storage_mb INT,
    IN p_ram_gb INT,
    IN p_price DECIMAL(10,2),
    IN p_stock_quantity INT,
    IN p_screen_size DECIMAL(4,1),
    IN p_touch_screen BOOLEAN,
    IN p_usb_port INT
)
BEGIN
    UPDATE equipment
    SET brand = p_brand,
        model = p_model,
        description = p_description,
        cpu = p_cpu,
        storage_mb = p_storage_mb,
        ram_gb = p_ram_gb,
        price = p_price,
        stock_quantity = p_stock_quantity
    WHERE equip_id = p_equip_id;

    UPDATE laptop
    SET screen_size = p_screen_size,
        touch_screen = p_touch_screen,
        usb_port = p_usb_port
    WHERE equip_id = p_equip_id;
END $$

DELIMITER ;

--delete equipment
DELIMITER $$

CREATE PROCEDURE sp_equipment_delete(IN p_equip_id INT)
BEGIN
    DELETE FROM equipment WHERE equip_id = p_equip_id;  -- cascades to desktop/laptop
END $$

DELIMITER ;

--read equipment
DELIMITER $$

CREATE PROCEDURE sp_equipment_read(IN p_equip_id INT)
BEGIN
    SELECT e.*, d.psu_watts, d.motherboard_form,
           l.screen_size, l.touch_screen, l.usb_port
    FROM equipment e
    LEFT JOIN desktop d ON e.equip_id = d.equip_id
    LEFT JOIN laptop l ON e.equip_id = l.equip_id
    WHERE e.equip_id = p_equip_id;
END $$

DELIMITER ;

-- sales by equipment type:

--desktops
DELIMITER $$
CREATE PROCEDURE sp_sold_desktops()
BEGIN
    SELECT 
        CONCAT(c.name, ' ', c.last_name) AS client_full_name,
        c.phone,
        c.email,
        e.model AS equipment_model,
        s.total_amount AS equipment_price
    FROM sale s
    JOIN client c ON s.client_id = c.client_id
    JOIN equipment e ON s.product_id = e.equip_id
    JOIN desktop d ON e.equip_id = d.equip_id;
END $$

DELIMITER ;

--laptops
DELIMITER $$
CREATE PROCEDURE sp_sold_laptops()
BEGIN
    SELECT 
        CONCAT(c.name, ' ', c.last_name) AS client_full_name,
        c.phone,
        c.email,
        e.model AS equipment_model,
        s.total_amount AS equipment_price
    FROM sale s
    JOIN client c ON s.client_id = c.client_id
    JOIN equipment e ON s.product_id = e.equip_id
    JOIN laptop l ON e.equip_id = l.equip_id;
END $$

DELIMITER ;

-- sales by interval

DELIMITER $$

CREATE PROCEDURE sp_sales_summary_by_interval(
    IN p_start_date DATE,
    IN p_end_date DATE
)
BEGIN
    SELECT 
        COUNT(*) AS total_sales,
        SUM(total_amount) AS total_revenue,
        SUM(CASE WHEN d.equip_id IS NOT NULL THEN 1 ELSE 0 END) AS total_desktops,
        SUM(CASE WHEN l.equip_id IS NOT NULL THEN 1 ELSE 0 END) AS total_laptops
    FROM sale s
    JOIN equipment e ON s.product_id = e.equip_id
    LEFT JOIN desktop d ON e.equip_id = d.equip_id
    LEFT JOIN laptop l ON e.equip_id = l.equip_id
    WHERE DATE(s.sale_date) BETWEEN p_start_date AND p_end_date;
END $$

DELIMITER ;