-- 1) Agregar columna descripcion a productos
ALTER TABLE productos ADD COLUMN descripcion VARCHAR(255) NULL;

-- 2) Alinear los 5 productos precargados con las 3 marcas y sus descripciones reales
UPDATE productos
SET nombre = 'Balón Abastible 15 KG Oferta Web',
    marca = 'abastible',
    precio = 24500,
    stock = 25,
    categoria = 'gas',
    descripcion = 'Cilindro de 15 KG ideal para calefacción y cocina del hogar con entrega rápida.'
WHERE id = 1;

UPDATE productos
SET nombre = 'Regulador Certificado Abastible',
    marca = 'abastible',
    precio = 12990,
    stock = 30,
    categoria = 'extra',
    descripcion = 'Regulador de presión certificado SEC con manguera incluida para mayor seguridad.'
WHERE id = 2;

UPDATE productos
SET nombre = 'Balón Gasco 11 KG Hogar',
    marca = 'gasco',
    precio = 20500,
    stock = 20,
    categoria = 'gas',
    descripcion = 'Formato práctico y rendidor para calefón y cocina diaria en el hogar.'
WHERE id = 3;

UPDATE productos
SET nombre = 'Balón Gasco 45 KG Industrial',
    marca = 'gasco',
    precio = 69990,
    stock = 10,
    categoria = 'gas',
    descripcion = 'Alta capacidad y autonomía continua para negocios, restaurantes y sistemas centrales.'
WHERE id = 4;

UPDATE productos
SET nombre = 'Balón Lipigas 15 KG Familiar',
    marca = 'lipigas',
    precio = 26500,
    stock = 22,
    categoria = 'gas',
    descripcion = 'El formato preferido por las familias de Chillán con sello de seguridad Lipigas.'
WHERE id = 5;

-- 3) Actualizar clientes y ventas precargadas a Chillán y alrededores
UPDATE clientes SET direccion = 'Av. Collín 540, Chillán' WHERE id = 1;
UPDATE clientes SET direccion = 'Av. O''Higgins 1420, Chillán Viejo' WHERE id = 2;
UPDATE clientes SET direccion = 'Calle Vicuña Mackenna 380, San Carlos' WHERE id = 3;
UPDATE clientes SET direccion = 'Av. Ecuador 890, Chillán' WHERE id = 4;
UPDATE clientes SET direccion = 'Camino a Coihueco Km 3, Coihueco' WHERE id = 5;

UPDATE ventas
SET direccion_despacho = 'Av. Collín 540, Chillán',
    total = 24500,
    detalle = '1 x Balón Abastible 15 KG Oferta Web'
WHERE id = 1;

UPDATE ventas
SET direccion_despacho = 'Av. O''Higgins 1420, Chillán Viejo',
    total = 33490,
    detalle = '1 x Balón Gasco 11 KG Hogar, 1 x Regulador Certificado Abastible'
WHERE id = 2;

UPDATE ventas
SET direccion_despacho = 'Calle Vicuña Mackenna 380, San Carlos',
    total = 26500,
    detalle = '1 x Balón Lipigas 15 KG Familiar'
WHERE id = 3;

UPDATE ventas
SET direccion_despacho = 'Av. Ecuador 890, Chillán',
    total = 69990,
    detalle = '1 x Balón Gasco 45 KG Industrial'
WHERE id = 4;

UPDATE ventas
SET direccion_despacho = 'Camino a Coihueco Km 3, Coihueco',
    total = 49000,
    detalle = '2 x Balón Abastible 15 KG Oferta Web'
WHERE id = 5;