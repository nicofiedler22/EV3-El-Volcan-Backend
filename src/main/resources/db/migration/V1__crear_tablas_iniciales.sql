CREATE TABLE IF NOT EXISTS clientes (
                                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                        nombre VARCHAR(60) NOT NULL,
    apellido VARCHAR(60) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    telefono VARCHAR(20),
    direccion VARCHAR(200),
    tipo_consumo VARCHAR(50)
    );

CREATE TABLE IF NOT EXISTS productos (
                                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                         nombre VARCHAR(120) NOT NULL,
    marca VARCHAR(50) NOT NULL,
    precio INT NOT NULL,
    stock INT NOT NULL,
    categoria VARCHAR(50),
    activo BOOLEAN DEFAULT TRUE
    );

CREATE TABLE IF NOT EXISTS ventas (
                                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                      id_cliente BIGINT NOT NULL,
                                      fecha DATETIME,
                                      total INT NOT NULL,
                                      estado VARCHAR(50),
    direccion_despacho VARCHAR(200) NOT NULL
    );