CREATE DATABASE IF NOT EXISTS bdga_2023630291;

USE bdga_2023630291;

CREATE TABLE stock (
    id_articulo INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(256) NOT NULL,
    descripcion VARCHAR(256) NOT NULL,
    precio DECIMAL(10,2) NOT NULL
);

CREATE TABLE fotos_articulos (

    id_foto INT AUTO_INCREMENT PRIMARY KEY,
    foto LONGBLOB NOT NULL,
    id_articulo INT NOT NULL,

    CONSTRAINT fk_foto_articulo
        FOREIGN KEY (id_articulo)
        REFERENCES stock(id_articulo)
);