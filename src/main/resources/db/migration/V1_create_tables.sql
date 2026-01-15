CREATE TABLE seller(
    id SERIAL PRIMARY KEY,
    name VARCHAR (200),
    phone_whatsapp VARCHAR (50),
    config_pagos TEXT
);
CREATE TABLE product(
    id SERIAL PRIMARY KEY,
    seller_id INTEGER REFERENCES seller(id),
    title VARCHAR (200),
    description TEXT,
    price NUMERIC
);
CREATE TABLE product_image(
    id SERIAL PRIMARY KEY,
    product_id INTEGER REFERENCES product(id),
    url TEXT,
    position INTEGER
);
CREATE TABLE client(
    id SERIAL PRIMARY KEY,
    name VARCHAR (200),
    phone VARCHAR(50),
    email VARCHAR(200),
    address TEXT
);
CREATE TABLE orders(
    id SERIAL PRIMARY KEY,
    product_id INTEGER REFERENCES product(id),
    client_id INTEGER REFERENCES client(id),
    size VARCHAR(50),
    status VARCHAR(50),
    created_at TIMESTAMP
);

