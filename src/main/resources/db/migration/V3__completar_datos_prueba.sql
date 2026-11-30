-- Completar 5 clientes (ya existe 1 en V2, agregamos 4)
INSERT INTO clientes (nombre, apellido, email, telefono, direccion, tipo_consumo)
VALUES
    ('Camila', 'Rojas', 'camila.rojas@correo.cl', '+56987654321', 'Av. Providencia 1234, Providencia', 'Minorista'),
    ('Sebastián', 'Pérez', 'sebastian.perez@empresa.cl', '+56923456789', 'Av. Apoquindo 4500, Las Condes', 'Mayorista'),
    ('Valentina', 'Muñoz', 'vale.munoz@correo.cl', '+56934567890', 'Av. Irarrázaval 2800, Ñuñoa', 'Minorista'),
    ('Brandon', 'Palma', 'brandon.palma@gastronomia.cl', '+56945678901', 'Gran Avenida 5100, San Miguel', 'Mayorista');

-- Completar 5 productos (ya existen 2 en V2, agregamos 3)
INSERT INTO productos (nombre, marca, precio, stock, categoria, activo)
VALUES
    ('Olla a Presión Acero Inox 6L', 'Magefesa', 54990, 20, 'Menaje', true),
    ('Batidora de Pedestal 600W', 'KitchenAid', 249990, 8, 'Electrohogar', true),
    ('Set de Cuchillos Chef 6 Piezas', 'Tramontina', 32990, 25, 'Cuchillería', true);

-- Insertar 5 ventas (no había ninguna en V2)
INSERT INTO ventas (id_cliente, fecha, total, estado, direccion_despacho)
VALUES
    (1, '2026-11-10 10:30:00', 89990, 'ENTREGADO', 'Av. Vicuña Mackenna 4500, Macul'),
    (2, '2026-11-11 14:15:00', 79980, 'ENTREGADO', 'Av. Apoquindo 4500, Las Condes'),
    (3, '2026-11-12 16:45:00', 24990, 'EN_CAMINO', 'Av. Providencia 1234, Providencia'),
    (4, '2026-11-14 11:20:00', 282980, 'PAGADO', 'Av. Irarrázaval 2800, Ñuñoa'),
    (5, '2026-11-16 09:50:00', 54990, 'PENDIENTE', 'Gran Avenida 5100, San Miguel');