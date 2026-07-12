CREATE DATABASE IF NOT EXISTS bdgc_2023630291;

USE bdgc_2023630291;

CREATE TABLE stock (
    id_articulo INT PRIMARY KEY,
    cantidad INT NOT NULL
);

CREATE TABLE carrito_compra (

    id_usuario INT NOT NULL,
    id_articulo INT NOT NULL,
    cantidad INT NOT NULL,
    CONSTRAINT uk_carrito
        UNIQUE(id_usuario,id_articulo),

    CONSTRAINT fk_carrito_stock
        FOREIGN KEY (id_articulo)
        REFERENCES stock(id_articulo)
);