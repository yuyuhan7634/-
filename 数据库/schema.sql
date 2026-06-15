CREATE TABLE house_standard (
    id INT AUTO_INCREMENT PRIMARY KEY,
    area DECIMAL(10,2) NOT NULL UNIQUE,
    min_score INT NOT NULL
);

CREATE TABLE house (
    house_no VARCHAR(50) PRIMARY KEY,
    area DECIMAL(10,2) NOT NULL,
    status INT NOT NULL,
    rent_per_sqm DECIMAL(10,2) NOT NULL
);

CREATE TABLE resident (
    id INT AUTO_INCREMENT PRIMARY KEY,
    owner_name VARCHAR(50) NOT NULL,
    department VARCHAR(100) NOT NULL,
    title VARCHAR(50) NOT NULL,
    family_size INT NOT NULL,
    score INT NOT NULL,
    house_no VARCHAR(50) NOT NULL UNIQUE,
    house_area DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (house_no) REFERENCES house(house_no)
);

CREATE TABLE rent_bill (
    id INT AUTO_INCREMENT PRIMARY KEY,
    house_no VARCHAR(50) NOT NULL,
    owner_name VARCHAR(50) NOT NULL,
    bill_month VARCHAR(10) NOT NULL,
    rent_amount DECIMAL(10,2) NOT NULL,
    create_time DATE,
    FOREIGN KEY (house_no) REFERENCES house(house_no)
);

CREATE TABLE application (
    apply_no VARCHAR(50) PRIMARY KEY,
    applicant_name VARCHAR(50) NOT NULL,
    department VARCHAR(100) NOT NULL,
    apply_type INT NOT NULL,
    apply_status INT NOT NULL,
    req_area DECIMAL(10,2),
    old_house_no VARCHAR(50),
    allocated_house_no VARCHAR(50),
    title VARCHAR(50),
    family_size INT,
    score INT,
    old_house_area DECIMAL(10,2),
    reject_reason VARCHAR(500),
    create_time DATETIME,
    process_time DATETIME
);
