# GUÍA: Crear Animales con Imágenes en ePaws API

## Problema Identificado ❌
Las imágenes NO se estaban guardando en la tabla `imagenes_animales` al crear un animal porque:
1. El endpoint anterior solo guardaba el animal sin procesar las URLs de imágenes
2. No existía un método para guardar las imágenes relacionadas

## Solución Implementada ✅

### 1. Nuevo DTO: `AnimalConImagenesDTO`
Se creó un objeto de transferencia de datos que permite enviar el animal junto con un array de URLs de imágenes.

### 2. Nuevo método en `AnimalService`: `crearConImagenes()`
Este método:
- Valida que la organización existe
- Crea y guarda el animal
- Guarda cada imagen asociada al animal en la tabla `imagenes_animales`
- Extrae automáticamente el nombre del archivo y tipo MIME de cada URL

### 3. Nuevo endpoint en `AnimalController`
**POST** `/api/animales/con-imagenes`

---

## Cómo Usar en Postman 📮

### Opción 1: Crear Animal CON Imágenes (RECOMENDADO)

**Endpoint:** `POST http://localhost:8080/api/animales/con-imagenes`

**Headers:**
```
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "idOrganizacion": 1,
  "nombre": "Bobby",
  "especie": "Perro",
  "edad": 3,
  "unidadEdad": "Años",
  "sexo": "Macho",
  "estado": "Disponible",
  "descripcion": "Perro muy amigable y juguetón, rescatado de la calle",
  "imagenes": [
    "https://cdn.wamiz.fr/cdn-cgi/image/format=auto,quality=80,width=1200,height=675,fit=cover/article/main-picture/62e8d3b0bc742358308404.jpg",
    "https://smylepets.com/wp-content/uploads/2021/03/adobestock_310628038-min-1200x800.jpeg",
    "https://i.ytimg.com/vi/gCYcHz2k5x0/maxresdefault.jpg"
  ]
}
```

**Respuesta Exitosa (201 Created):**
```json
{
  "idAnimal": 5,
  "organizacion": {
    "idOrganizacion": 1,
    "nombre": "Refugio Esperanza"
  },
  "nombre": "Bobby",
  "especie": "Perro",
  "edad": 3,
  "unidadEdad": "Años",
  "sexo": "Macho",
  "estado": "Disponible",
  "descripcion": "Perro muy amigable y juguetón, rescatado de la calle",
  "creadoEn": "2025-11-04T12:30:45"
}
```

---

### Opción 2: Crear Animal SIN Imágenes (endpoint anterior)

**Endpoint:** `POST http://localhost:8080/api/animales`

**Body (raw JSON):**
```json
{
  "organizacion": {
    "idOrganizacion": 1
  },
  "nombre": "Luna",
  "especie": "Gato",
  "edad": 2,
  "unidadEdad": "Años",
  "sexo": "Hembra",
  "estado": "Disponible",
  "descripcion": "Gata muy cariñosa"
}
```

---

## Verificar las Imágenes Guardadas 🖼️

### Obtener todas las imágenes de un animal

**Endpoint:** `GET http://localhost:8080/api/imagenes-animales/animal/{idAnimal}`

**Ejemplo:** `GET http://localhost:8080/api/imagenes-animales/animal/5`

**Respuesta:**
```json
[
  {
    "idImagenAnimal": 10,
    "url": "https://cdn.wamiz.fr/cdn-cgi/image/format=auto,quality=80,width=1200,height=675,fit=cover/article/main-picture/62e8d3b0bc742358308404.jpg",
    "nombreArchivo": "62e8d3b0bc742358308404.jpg",
    "mime": "image/jpeg",
    "subidoEn": "2025-11-04T12:30:45"
  },
  {
    "idImagenAnimal": 11,
    "url": "https://smylepets.com/wp-content/uploads/2021/03/adobestock_310628038-min-1200x800.jpeg",
    "nombreArchivo": "adobestock_310628038-min-1200x800.jpeg",
    "mime": "image/jpeg",
    "subidoEn": "2025-11-04T12:30:45"
  },
  {
    "idImagenAnimal": 12,
    "url": "https://i.ytimg.com/vi/gCYcHz2k5x0/maxresdefault.jpg",
    "nombreArchivo": "maxresdefault.jpg",
    "mime": "image/jpeg",
    "subidoEn": "2025-11-04T12:30:45"
  }
]
```

---

## Validaciones ⚠️

El sistema valida automáticamente:
- ✅ La organización debe existir
- ✅ El nombre no puede exceder 100 caracteres
- ✅ La especie es obligatoria (Perro, Gato, Otro)
- ✅ La edad debe estar entre 0 y 50
- ✅ La descripción no puede exceder 5000 caracteres
- ✅ Cada URL de imagen no puede exceder 1024 caracteres

---

## Valores por Defecto

Si no especificas estos campos, el sistema usará:
- `unidadEdad`: "Años"
- `sexo`: "No_especificado"
- `estado`: "Disponible"

---

## Tipos MIME Soportados Automáticamente

El sistema detecta automáticamente el tipo MIME basado en la extensión:
- `.jpg` o `.jpeg` → `image/jpeg`
- `.png` → `image/png`
- `.gif` → `image/gif`
- `.webp` → `image/webp`
- Por defecto → `image/jpeg`

---

## Resumen de Cambios en la Base de Datos

Ahora cuando creas un animal con imágenes:

1. **Tabla `animales`**: Se guarda el registro del animal
2. **Tabla `imagenes_animales`**: Se guardan TODAS las URLs de imágenes con:
   - `id_animal`: Relación con el animal
   - `url`: URL completa de la imagen
   - `nombre_archivo`: Nombre extraído de la URL
   - `mime`: Tipo de archivo detectado automáticamente
   - `subido_en`: Fecha y hora del registro

---

## Ejemplos Adicionales

### Crear un Gato con 2 imágenes
```json
{
  "idOrganizacion": 2,
  "nombre": "Michi",
  "especie": "Gato",
  "edad": 6,
  "unidadEdad": "Meses",
  "sexo": "Hembra",
  "estado": "Disponible",
  "descripcion": "Gatita muy tierna y juguetona",
  "imagenes": [
    "https://ejemplo.com/gato1.jpg",
    "https://ejemplo.com/gato2.png"
  ]
}
```

### Crear un animal sin imágenes (array vacío)
```json
{
  "idOrganizacion": 1,
  "nombre": "Rex",
  "especie": "Perro",
  "edad": 5,
  "unidadEdad": "Años",
  "descripcion": "Perro guardián muy leal",
  "imagenes": []
}
```

### Crear un animal sin especificar imágenes
```json
{
  "idOrganizacion": 1,
  "nombre": "Firulais",
  "especie": "Perro",
  "edad": 4,
  "unidadEdad": "Años",
  "descripcion": "Perro muy activo"
}
```

---

## Endpoint para Obtener Todas las Imágenes

**GET** `http://localhost:8080/api/imagenes-animales`

Devuelve todas las imágenes de todos los animales en la base de datos.

---

## ✅ Confirmación

Ahora las imágenes SÍ se guardan correctamente en la tabla `imagenes_animales` cuando usas el endpoint `/api/animales/con-imagenes`.

