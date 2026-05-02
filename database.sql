CREATE DATABASE spring_boot_restful_api;

USE spring_boot_restful_api;

CREATE TABLE users(
    username            VARCHAR(100) NOT NULL,
    password            VARCHAR(100) NOT NULL,
    name                VARCHAR(100) NOT NULL,
    token               VARCHAR(100),
    token_expired_at    BIGINT,
    PRIMARY KEY (username),
    UNIQUE (token)
) ENGINE InnoDB;

CREATE TABLE areas(
    area_code    VARCHAR(3) NOT NULL,
    region      TEXT,
    is_active    TINYINT DEFAULT 1,
    updated_at   DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (area_code)
)

CREATE TABLE couriers(
    initial             VARCHAR(3) NOT NULL,
    username            VARCHAR(100) NOT NULL UNIQUE,
    password            VARCHAR(100) NOT NULL,
    name                VARCHAR(100),
    address             TEXT,
    phone               VARCHAR(20),
    courier_area_code   VARCHAR(3),
    registered_date     DATETIME DEFAULT CURRENT_TIMESTAMP,
    is_active           TINYINT DEFAULT 1,
    token               VARCHAR(100) UNIQUE,
    token_expired_at    BIGINT,
    updated_at          DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (initial),
    FOREIGN KEY fk_areas_couriers (courier_area_code) REFERENCES areas (area_code)
) ENGINE InnoDB;

CREATE TABLE sellers
(
    id                  VARCHAR(100) NOT NULL,
    init_courier        VARCHAR(3) DEFAULT "",
    username            VARCHAR(100) NOT NULL UNIQUE,
    password            VARCHAR(100) NOT NULL,
    name                VARCHAR(100) DEFAULT "",
    address             TEXT,
    phone               VARCHAR(20) DEFAULT "",
    bank_name           VARCHAR(100) DEFAULT "",
    bank_account        VARCHAR(50) DEFAULT "",
    account_holder_name VARCHAR(100) DEFAULT "",
    seller_area_code    VARCHAR(3) DEFAULT "",
    registered_date     DATETIME DEFAULT CURRENT_TIMESTAMP,
    is_active           TINYINT DEFAULT 1,
    token               VARCHAR(100) UNIQUE,
    token_expired_at    BIGINT,
    updated_at          DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
) ENGINE InnoDB;

CREATE TABLE packets
(
    id                  VARCHAR(12) NOT NULL,
    pick_up_courier     VARCHAR(3) NOT NULL,
    delivery_courier    VARCHAR(3) DEFAULT "",
    seller_id           VARCHAR(100) DEFAULT "",
    packet_area_code    VARCHAR(3) DEFAULT "",
    photo_packet_label  VARCHAR(255) NOT NULL,
    pick_up_date        DATETIME DEFAULT CURRENT_TIMESTAMP,
    delivery_date       DATETIME,
    delivered_date      DATETIME,
    transaction_date    DATETIME,
    user_transaction    VARCHAR(100) DEFAULT "",
    price_packet        INT NOT NULL,
    shipping_cost       INT NOT NULL,
    is_paid_cash        TINYINT DEFAULT 0,
    is_return_packet    TINYINT DEFAULT 0,
    status_packet       TINYINT DEFAULT 0,
    updated_at          DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    FOREIGN KEY fk_couriers_packets (pick_up_courier) REFERENCES couriers (initial)
)
