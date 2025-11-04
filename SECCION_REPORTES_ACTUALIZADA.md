## 6. REPORTES - `/api/reportes` ✨ **MÓDULO ACTUALIZADO**

### 6.1 Obtener todos los reportes
- **Método**: `GET`
- **URL**: `http://localhost:8080/api/reportes`
- **Respuesta exitosa**: 200 OK - Array de reportes

### 6.2 Obtener reporte por ID
- **Método**: `GET`
- **URL**: `http://localhost:8080/api/reportes/{id}`
- **Ejemplo**: `http://localhost:8080/api/reportes/1`
- **Respuesta exitosa**: 200 OK
- **Respuesta error**: 404 Not Found

### 6.3 Obtener reportes por usuario
- **Método**: `GET`
- **URL**: `http://localhost:8080/api/reportes/usuario/{idUsuario}`
- **Ejemplo**: `http://localhost:8080/api/reportes/usuario/1`
- **Respuesta exitosa**: 200 OK - Array de reportes

### 6.4 Obtener reportes por veterinaria
- **Método**: `GET`
- **URL**: `http://localhost:8080/api/reportes/veterinaria/{idVeterinaria}`
- **Ejemplo**: `http://localhost:8080/api/reportes/veterinaria/1`
- **Respuesta exitosa**: 200 OK - Array de reportes

### 6.5 Obtener reportes por organización ✨ **NUEVO**
- **Método**: `GET`
- **URL**: `http://localhost:8080/api/reportes/organizacion/{idOrganizacion}`
- **Ejemplo**: `http://localhost:8080/api/reportes/organizacion/1`
- **Descripción**: Obtiene todos los reportes asignados a una organización específica
- **Respuesta exitosa**: 200 OK - Array de reportes

### 6.6 Obtener reportes por estado
- **Método**: `GET`
- **URL**: `http://localhost:8080/api/reportes/estado/{estado}`
- **Ejemplo**: `http://localhost:8080/api/reportes/estado/Pendiente`
- **Estados válidos**: `Pendiente`, `En_proceso`, `Cerrado`
- **Respuesta exitosa**: 200 OK - Array de reportes

### 6.7 Crear reporte ✨ **ACTUALIZADO**
- **Método**: `POST`
- **URL**: `http://localhost:8080/api/reportes`
- **Headers**: 
  - `Content-Type: application/json`
- **Body** (JSON) - Ejemplo completo con todos los campos:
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
  "descripcion": "Se encontró un perro con herida en la pata derecha cerca del parque central",
  "ubicacion": "Parque Central, San Salvador",
  "fotoUrl": "https://ejemplo.com/fotos/perro-herido-123.jpg",
  "estado": "Pendiente"
}
```
- **Body** (JSON) - Ejemplo solo con organización y foto:
```json
{
  "usuario": {
    "idUsuario": 1
  },
  "organizacion": {
    "idOrganizacion": 1
  },
  "titulo": "Gato abandonado en calle",
  "descripcion": "Gato encontrado sin collar, aparenta estar abandonado",
  "ubicacion": "Colonia Escalón, San Salvador",
  "fotoUrl": "https://i.imgur.com/ejemplo-gato.jpg",
  "estado": "Pendiente"
}
```
- **Body** (JSON) - Ejemplo solo con veterinaria (sin foto):
```json
{
  "usuario": {
    "idUsuario": 1
  },
  "veterinaria": {
    "idVeterinaria": 1
  },
  "titulo": "Animal herido en zona céntrica",
  "descripcion": "Se encontró un perro con una herida en la pata derecha",
  "ubicacion": "Parque Central, San Salvador",
  "estado": "Pendiente"
}
```
- **Campos obligatorios**: 
  - `usuario`: Usuario que reporta
  - `titulo`: Título del reporte (5-150 caracteres)
  - `descripcion`: Descripción detallada (10-5000 caracteres)
- **Campos opcionales**: 
  - `veterinaria`: Asignar a una veterinaria
  - `organizacion`: Asignar a una organización de rescate ✨ **NUEVO**
  - `ubicacion`: Ubicación donde se encontró el animal
  - `fotoUrl`: URL de la foto del animal reportado (máximo 500 caracteres) ✨ **NUEVO**
  - `estado`: Estado del reporte (por defecto: "Pendiente")
- **Estados válidos**: `Pendiente`, `En_proceso`, `Cerrado`
- **Respuesta exitosa**: 201 Created

### 6.8 Actualizar reporte ✨ **ACTUALIZADO**
- **Método**: `PUT`
- **URL**: `http://localhost:8080/api/reportes/{id}`
- **Ejemplo**: `http://localhost:8080/api/reportes/1`
- **Headers**: 
  - `Content-Type: application/json`
- **Body** (JSON):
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
  "titulo": "Perro herido - En tratamiento",
  "descripcion": "Se encontró un perro con herida en la pata derecha, ya está siendo atendido",
  "ubicacion": "Parque Central, San Salvador",
  "fotoUrl": "https://ejemplo.com/fotos/perro-actualizado.jpg",
  "estado": "En_proceso"
}
```
- **Nota**: Ahora puedes actualizar la asignación a organización y la foto
- **Respuesta exitosa**: 200 OK
- **Respuesta error**: 404 Not Found

### 6.9 Eliminar reporte
- **Método**: `DELETE`
- **URL**: `http://localhost:8080/api/reportes/{id}`
- **Ejemplo**: `http://localhost:8080/api/reportes/1`
- **Respuesta exitosa**: 204 No Content

---

### 📋 Flujo Típico del Módulo de Reportes

1. **Ciudadano reporta un animal** → `POST /api/reportes` (incluye foto y ubicación)
2. **Se asigna a una organización** → `PUT /api/reportes/{id}` (agregar `organizacion`)
3. **Organización revisa sus reportes** → `GET /api/reportes/organizacion/{id}`
4. **Se asigna a veterinaria si necesita atención** → `PUT /api/reportes/{id}` (agregar `veterinaria`)
5. **Se actualiza el estado** → `PUT /api/reportes/{id}` (cambiar a "En_proceso" o "Cerrado")

