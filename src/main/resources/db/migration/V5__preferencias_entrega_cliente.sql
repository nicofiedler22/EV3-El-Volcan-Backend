ALTER TABLE clientes
    ADD COLUMN horario_entrega VARCHAR(60) NULL,
    ADD COLUMN tipo_valvula VARCHAR(80) NULL,
    ADD COLUMN tiene_envase VARCHAR(80) NULL;

UPDATE clientes
SET horario_entrega = 'Mañana (09:00 - 13:00)',
    tipo_valvula = 'Válvula Tradicional (Clip)',
    tiene_envase = 'Sí, tengo envase para intercambio'
WHERE horario_entrega IS NULL;