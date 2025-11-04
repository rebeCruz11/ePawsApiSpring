# 🔄 ACTUALIZACIONES IMPLEMENTADAS - Módulo de Reportes

## ✅ Cambios Realizados

### 1. Modelo `Reporte.java`
Se agregaron dos nuevos campos:

- **`id_organizacion`**: Relación con la tabla `organizaciones` para asignar reportes a organizaciones de rescate
- **`foto_url`**: Campo para almacenar la URL de la foto del animal reportado (hasta 500 caracteres)

### 2. Controlador `ReporteController.java`
Se agregó nuevo endpoint:

- **GET `/api/reportes/organizacion/{idOrganizacion}`**: Obtener todos los reportes asignados a una organización específica

### 3. Repositorio `ReporteRepository.java`
Se agregó método:

- `findByOrganizacionIdOrganizacion(Integer idOrganizacion)`: Para buscar reportes por organización

### 4. Servicio `ReporteService.java`
Se agregaron:

- Método `obtenerPorOrganizacion()`: Obtiene reportes filtrados por organización
- Actualización del método `actualizar()`: Ahora incluye `fotoUrl` y `organizacion` en las actualizaciones

---

## 📝 SCRIPT SQL PARA LA BASE DE DATOS

Ejecuta el siguiente script en tu base de datos MySQL:

```sql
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

-- 3. Agregar índice para mejorar rendimiento
CREATE INDEX idx_reportes_organizacion ON reportes(id_organizacion);

-- 4. Verificar la estructura actualizada
DESCRIBE reportes;
```

---

## 🧪 DATOS DE PRUEBA

Para probar el módulo actualizado, puedes insertar estos datos de ejemplo:

```sql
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

-- Ejemplo 3: Reporte completo (organización + veterinaria + foto)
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
```

---

## 🚀 NUEVOS ENDPOINTS DISPONIBLES

### GET `/api/reportes/organizacion/{idOrganizacion}`
Obtener todos los reportes asignados a una organización específica.

**Ejemplo en Postman:**
- **Método**: `GET`
- **URL**: `http://localhost:8080/api/reportes/organizacion/1`
- **Response**: Array de reportes asignados a la organización con ID 1

---

## 📋 CREAR REPORTE ACTUALIZADO

Ahora puedes crear reportes con los nuevos campos:

### POST `/api/reportes` - ACTUALIZADO

**Headers:**
```
Content-Type: application/json
```

**Body (JSON) - Ejemplo Completo:**
```json
{
  "usuario": {
    "idUsuario": 1
  },
  "veterinaria": {
    "idVeterinaria": 1
  },
  "organizacion": {
    "idOrganizacion": 1
  },
  "titulo": "Perro herido necesita atención urgente",
  "descripcion": "Se encontró un perro con herida en la pata derecha cerca del parque central. Parece tener hambre y sed.",
  "ubicacion": "Parque Central, San Salvador",
  "fotoUrl": "https://ejemplo.com/fotos/perro-herido-123.jpg",
  "estado": "Pendiente"
}
```

**Campos opcionales:**
- `veterinaria`: Puedes omitirlo si solo quieres asignar a organización
- `organizacion`: Puedes omitirlo si solo quieres asignar a veterinaria
- `fotoUrl`: Puedes omitirlo si no hay foto disponible

**Ejemplo solo con organización:**
```json
{
  "usuario": {
    "idUsuario": 1
  },
  "organizacion": {
    "idOrganizacion": 1
  },
  "titulo": "Gato abandonado",
  "descripcion": "Gato encontrado sin collar en la calle",
  "ubicacion": "Colonia Escalón",
  "fotoUrl": "https://i.imgur.com/ejemplo.jpg",
  "estado": "Pendiente"
}
```

---

## 🔍 CONSULTAS ÚTILES

### Ver todos los reportes con sus asignaciones:
```sql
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
```

### Ver reportes con foto:
```sql
SELECT * FROM reportes WHERE foto_url IS NOT NULL;
```

### Ver reportes pendientes asignados a una organización:
```sql
SELECT * FROM reportes 
WHERE estado = 'Pendiente' 
  AND id_organizacion = 1;
```

---

## ⚠️ ROLLBACK (Si necesitas revertir cambios)

```sql
ALTER TABLE reportes DROP FOREIGN KEY fk_reportes_organizacion;
ALTER TABLE reportes DROP COLUMN id_organizacion;
ALTER TABLE reportes DROP COLUMN foto_url;
DROP INDEX idx_reportes_organizacion ON reportes;
```

---

## 📊 RESUMEN DE ENDPOINTS DE REPORTES

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/reportes` | Obtener todos los reportes |
| GET | `/api/reportes/{id}` | Obtener un reporte por ID |
| GET | `/api/reportes/usuario/{idUsuario}` | Reportes de un usuario |
| GET | `/api/reportes/veterinaria/{idVeterinaria}` | Reportes de una veterinaria |
| GET | `/api/reportes/organizacion/{idOrganizacion}` | Reportes de una organización ✨ **NUEVO** |
| GET | `/api/reportes/estado/{estado}` | Reportes por estado |
| POST | `/api/reportes` | Crear reporte (ahora con foto y organización) ✨ **ACTUALIZADO** |
| PUT | `/api/reportes/{id}` | Actualizar reporte ✨ **ACTUALIZADO** |
| DELETE | `/api/reportes/{id}` | Eliminar reporte |

---

## ✅ FLUJO COMPLETO DEL MÓDULO DE REPORTES

### 1. Ciudadano reporta animal
```
POST /api/reportes
- Usuario registra el reporte
- Agrega foto del animal (fotoUrl)
- Especifica ubicación
- Estado inicial: "Pendiente"
```

### 2. Asignación a organización
```
PUT /api/reportes/{id}
- Se asigna id_organizacion
- La organización puede ver el reporte con:
  GET /api/reportes/organizacion/{idOrganizacion}
```

### 3. Asignación a veterinaria (si requiere atención médica)
```
PUT /api/reportes/{id}
- Se asigna id_veterinaria
- Se puede cambiar estado a "En_proceso"
```

### 4. Cierre del caso
```
PUT /api/reportes/{id}
- Estado cambia a "Cerrado"
- Se agregan comentarios finales
```

---

## 🎯 CUMPLIMIENTO DE REQUISITOS

| Requisito | Estado | Implementación |
|-----------|--------|----------------|
| ✅ Ciudadanos reportan animales | COMPLETO | Endpoint POST /api/reportes |
| ✅ Foto del animal | COMPLETO | Campo `foto_url` |
| ✅ Asignación a organizaciones | COMPLETO | Campo `id_organizacion` + endpoint GET |
| ✅ Asignación a veterinarias | COMPLETO | Campo `id_veterinaria` existente |

**Módulo de Reportes: 100% COMPLETO** ✅

---

**Fecha de actualización**: 2025-01-03  
**Versión**: 2.0

