-- =====================================================================
-- V4: Autenticación real con roles (USER / ADMIN) y detalle de ventas
-- =====================================================================

-- 1) Tabla de usuarios del sistema (credenciales + rol).
--    La contraseña se guarda SIEMPRE cifrada con BCrypt (nunca en texto plano).
--    id_cliente es opcional: el ADMIN no necesita ser un cliente comprador.
CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    rol VARCHAR(20) NOT NULL,
    id_cliente BIGINT NULL,
    CONSTRAINT fk_usuarios_cliente FOREIGN KEY (id_cliente)
        REFERENCES clientes (id) ON DELETE CASCADE
);

-- 2) Resumen de productos comprados en cada venta (coherencia de la compra).
ALTER TABLE ventas ADD COLUMN detalle VARCHAR(1000) NULL;

-- 3) Detalle coherente para las 5 ventas precargadas en V3 (los totales coinciden con los precios).
UPDATE ventas SET detalle = '1 x Cafetera Espresso Volcán' WHERE id = 1 AND total = 89990;
UPDATE ventas SET detalle = '1 x Olla a Presión Acero Inox 6L, 1 x Sartén Antiadherente 24cm' WHERE id = 2 AND total = 79980;
UPDATE ventas SET detalle = '1 x Sartén Antiadherente 24cm' WHERE id = 3 AND total = 24990;
UPDATE ventas SET detalle = '1 x Batidora de Pedestal 600W, 1 x Set de Cuchillos Chef 6 Piezas' WHERE id = 4 AND total = 282980;
UPDATE ventas SET detalle = '1 x Olla a Presión Acero Inox 6L' WHERE id = 5 AND total = 54990;

-- 4) Cliente asociado al usuario de demostración con rol USER.
INSERT INTO clientes (nombre, apellido, email, telefono, direccion, tipo_consumo)
VALUES ('Cliente', 'Demo', 'cliente@duocuc.cl', '+56911112222', 'Av. Libertad 123, Chillán', 'Residencial (Hogar)');

-- 5) Usuarios precargados para poder iniciar sesión sin registrarse.
--    ADMIN  -> usuario: admin    | correo: admin@duocuc.cl   | contraseña: admin123
--    USER   -> usuario: cliente  | correo: cliente@duocuc.cl | contraseña: cliente123
INSERT INTO usuarios (username, email, password, rol, id_cliente)
VALUES ('admin', 'admin@duocuc.cl',
        '$2a$10$XRlnyMr0AA/Q7vITyYg//uPXglVMAcdP2ZLj/6ZfB/ZyL5ai3Zmw2',
        'ADMIN', NULL);

INSERT INTO usuarios (username, email, password, rol, id_cliente)
VALUES ('cliente', 'cliente@duocuc.cl',
        '$2a$10$OEWNufbbJBYE7vcxVaGMhuxJm/6UGI1vKmRLSoVtPcab5SNLZv7ba',
        'USER', (SELECT id FROM clientes WHERE email = 'cliente@duocuc.cl'));
