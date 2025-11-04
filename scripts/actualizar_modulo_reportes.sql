-- =========================================
-- Script para actualizar módulo de reportes
-- Fecha: 2025-01-03
-- =========================================

USE epaws;

-- 1. Agregar campo de organización a la tabla reportes
ALTER TABLE reportes
ADD COLUMN id_organizacion INT NULL AFTER id_veterinaria,
ADD CONSTRAINT fk_reportes_organizacion
    FOREIGN KEY (id_organizacion)
    REFERENCES organizaciones(id_organizacion)
    ON DELETE SET NULL;

-- 2. Agregar campo de foto URL a la tabla reportes
ALTER TABLE reportes
ADD COLUMN foto_url VARCHAR(500) NULL AFTER ubicacion;

-- 3. Agregar índice para mejorar el rendimiento de búsquedas por organización
CREATE INDEX idx_reportes_organizacion ON reportes(id_organizacion);

-- 4. Verificar la estructura actualizada
DESCRIBE reportes;

-- =========================================
-- Datos de ejemplo para probar el módulo
-- =========================================

-- Ejemplo 1: Reporte con foto y asignado a organización
INSERT INTO reportes (id_usuario, id_organizacion, titulo, descripcion, ubicacion, foto_url, estado, fecha_reporte)
VALUES (
    1,
    1,
    'Perro abandonado en parque',
    'Se encontró un perro de raza pequeña, aparentemente abandonado, con collar rojo',
    'Parque Cuscatlán, San Salvador',
    'https://ejemplo.com/fotos/perro-abandonado-001.jpg',
    'Pendiente',
    NOW()
);

-- Ejemplo 2: Reporte con foto y asignado a veterinaria
INSERT INTO reportes (id_usuario, id_veterinaria, titulo, descripcion, ubicacion, foto_url, estado, fecha_reporte)
VALUES (
    1,
    1,
    'Gato herido en zona residencial',
    'Gato con herida en pata trasera, necesita atención veterinaria urgente',
    'Colonia Escalón, San Salvador',
    'https://ejemplo.com/fotos/gato-herido-001.jpg',
    'Pendiente',
    NOW()
);

-- Ejemplo 3: Reporte con foto asignado a organización y veterinaria
INSERT INTO reportes (id_usuario, id_organizacion, id_veterinaria, titulo, descripcion, ubicacion, foto_url, estado, fecha_reporte)
VALUES (
    2,
    1,
    1,
    'Cachorro desnutrido encontrado',
    'Cachorro de aproximadamente 2 meses, presenta signos de desnutrición severa',
    'Mercado Central, San Salvador',
    'https://ejemplo.com/fotos/cachorro-desnutrido-001.jpg',
    'En_proceso',
    NOW()
);

-- =========================================
-- Consultas útiles para verificar
-- =========================================

-- Ver todos los reportes con sus asignaciones
SELECT
    r.id_reporte,
    r.titulo,
    r.ubicacion,
    r.foto_url,
    r.estado,
    u.nombre AS reportado_por,
    o.nombre_organizacion AS asignado_org,
    v.nombre_clinica AS asignado_vet,
    r.fecha_reporte
FROM reportes r
LEFT JOIN usuarios u ON r.id_usuario = u.id_usuario
LEFT JOIN organizaciones o ON r.id_organizacion = o.id_organizacion
LEFT JOIN veterinarias v ON r.id_veterinaria = v.id_veterinaria
ORDER BY r.fecha_reporte DESC;

-- Ver reportes asignados a una organización específica
SELECT * FROM reportes WHERE id_organizacion = 1;

-- Ver reportes con foto
SELECT * FROM reportes WHERE foto_url IS NOT NULL;

-- Ver reportes pendientes con foto
SELECT * FROM reportes WHERE estado = 'Pendiente' AND foto_url IS NOT NULL;

-- =========================================
-- Script de rollback (por si necesitas revertir)
-- =========================================

/*
-- Para revertir los cambios, ejecuta:
ALTER TABLE reportes DROP FOREIGN KEY fk_reportes_organizacion;
ALTER TABLE reportes DROP COLUMN id_organizacion;
ALTER TABLE reportes DROP COLUMN foto_url;
DROP INDEX idx_reportes_organizacion ON reportes;
*/

