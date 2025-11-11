-- Script para modificar la tabla registros_medicos
-- Cambia la relación de id_animal a id_reporte
-- Fecha: 2025-11-11

-- PASO 1: Eliminar la restricción de clave foránea existente con id_animal
ALTER TABLE registros_medicos
DROP FOREIGN KEY IF EXISTS registros_medicos_ibfk_1;

-- PASO 2: Eliminar el índice de id_animal si existe
ALTER TABLE registros_medicos
DROP INDEX IF EXISTS id_animal;

-- PASO 3: Eliminar la columna id_animal
ALTER TABLE registros_medicos
DROP COLUMN IF EXISTS id_animal;

-- PASO 4: Agregar la columna id_reporte
ALTER TABLE registros_medicos
ADD COLUMN id_reporte INT NOT NULL AFTER id_registro;

-- PASO 5: Crear índice para id_reporte
ALTER TABLE registros_medicos
ADD INDEX idx_id_reporte (id_reporte);

-- PASO 6: Agregar la restricción de clave foránea para id_reporte
ALTER TABLE registros_medicos
ADD CONSTRAINT fk_registros_medicos_reporte
FOREIGN KEY (id_reporte) REFERENCES reportes(id_reporte)
ON DELETE CASCADE
ON UPDATE CASCADE;

-- NOTA: Si tienes datos existentes en la tabla registros_medicos,
-- necesitarás migrarlos manualmente. Este script asume que puedes
-- eliminar los datos existentes o que la tabla está vacía.

-- Para verificar la estructura actualizada:
DESCRIBE registros_medicos;

-- Ejemplo de INSERT con la nueva estructura:
-- INSERT INTO registros_medicos (id_reporte, id_veterinaria, tipo_atencion, diagnostico, tratamiento, notas)
-- VALUES (1, 1, 'Consulta', 'Animal rescatado con heridas leves', 'Limpieza y desinfección', 'Seguimiento en 1 semana');

