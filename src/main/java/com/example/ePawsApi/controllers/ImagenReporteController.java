package com.example.ePawsApi.controllers;

import com.example.ePawsApi.models.ImagenReporte;
import com.example.ePawsApi.models.Reporte;
import com.example.ePawsApi.repositories.ImagenReporteRepository;
import com.example.ePawsApi.repositories.ReporteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/imagenes-reportes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ImagenReporteController {
    private final ImagenReporteRepository imagenReporteRepository;
    private final ReporteRepository reporteRepository;

    @Value("${upload.path:uploads/reportes}")
    private String uploadPath;

    @Value("${server.base-url:http://192.168.1.24:8080}")
    private String baseUrl;

    @GetMapping("/reporte/{idReporte}")
    public ResponseEntity<List<ImagenReporte>> obtenerPorReporte(@PathVariable Integer idReporte) {
        return ResponseEntity.ok(imagenReporteRepository.findByReporteIdReporte(idReporte));
    }

    @GetMapping
    public ResponseEntity<List<ImagenReporte>> obtenerTodas() {
        return ResponseEntity.ok(imagenReporteRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ImagenReporte> obtenerPorId(@PathVariable Integer id) {
        return imagenReporteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/upload/{idReporte}")
    public ResponseEntity<?> subirImagen(
            @PathVariable Integer idReporte,
            @RequestParam("imagen") MultipartFile file) {
        
        System.out.println("=== INICIO SUBIDA DE IMAGEN ===");
        System.out.println("ID Reporte: " + idReporte);
        System.out.println("Archivo recibido: " + (file != null ? file.getOriginalFilename() : "NULL"));
        System.out.println("Content-Type: " + (file != null ? file.getContentType() : "NULL"));
        System.out.println("Tamaño: " + (file != null ? file.getSize() : 0) + " bytes");
        
        try {
            // Validar que el reporte existe
            Reporte reporte = reporteRepository.findById(idReporte)
                    .orElseThrow(() -> new RuntimeException("Reporte no encontrado"));

            // Validar que el archivo no esté vacío
            if (file.isEmpty()) {
                System.err.println("ERROR: Archivo vacío");
                Map<String, String> error = new HashMap<>();
                error.put("error", "El archivo está vacío");
                return ResponseEntity.badRequest().body(error);
            }

            // Validar tipo de archivo (solo imágenes)
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                System.err.println("ERROR: Tipo de archivo inválido - " + contentType);
                Map<String, String> error = new HashMap<>();
                error.put("error", "Solo se permiten archivos de imagen. Tipo recibido: " + contentType);
                return ResponseEntity.badRequest().body(error);
            }

            // Crear directorio si no existe
            Path uploadDir = Paths.get(uploadPath);
            if (!Files.exists(uploadDir)) {
                System.out.println("Creando directorio: " + uploadDir.toAbsolutePath());
                Files.createDirectories(uploadDir);
            }

            // Generar nombre único para el archivo
            String originalFilename = file.getOriginalFilename();
            String extension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String filename = "reporte_" + idReporte + "_" + UUID.randomUUID() + extension;
            
            System.out.println("Nombre archivo generado: " + filename);

            // Guardar archivo
            Path filePath = uploadDir.resolve(filename);
            System.out.println("Guardando en: " + filePath.toAbsolutePath());
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            
            System.out.println("Archivo guardado exitosamente");

            // Crear registro en base de datos
            ImagenReporte imagenReporte = new ImagenReporte();
            imagenReporte.setReporte(reporte);
            imagenReporte.setUrl(baseUrl + "/uploads/reportes/" + filename);
            imagenReporte.setNombreArchivo(filename);
            imagenReporte.setMime(contentType);

            ImagenReporte guardada = imagenReporteRepository.save(imagenReporte);
            System.out.println("Registro guardado en BD con ID: " + guardada.getIdImagenReporte());

            // Actualizar fotoUrl en el reporte si es la primera imagen
            if (reporte.getFotoUrl() == null || reporte.getFotoUrl().isEmpty()) {
                reporte.setFotoUrl(guardada.getUrl());
                reporteRepository.save(reporte);
                System.out.println("fotoUrl actualizado en reporte");
            }

            Map<String, Object> response = new HashMap<>();
            response.put("mensaje", "Imagen subida exitosamente");
            response.put("imagen", guardada);
            
            System.out.println("=== FIN SUBIDA EXITOSA ===");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (IOException e) {
            System.err.println("ERROR IO: " + e.getMessage());
            e.printStackTrace();
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error al guardar el archivo: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        } catch (RuntimeException e) {
            System.err.println("ERROR RUNTIME: " + e.getMessage());
            e.printStackTrace();
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        } catch (Exception e) {
            System.err.println("ERROR GENERAL: " + e.getMessage());
            e.printStackTrace();
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error inesperado: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        try {
            ImagenReporte imagen = imagenReporteRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Imagen no encontrada"));

            // Intentar eliminar archivo físico
            try {
                String filename = imagen.getNombreArchivo();
                if (filename != null) {
                    Path filePath = Paths.get(uploadPath).resolve(filename);
                    Files.deleteIfExists(filePath);
                }
            } catch (IOException e) {
                // Log pero no fallar si no se puede eliminar el archivo
                System.err.println("No se pudo eliminar el archivo: " + e.getMessage());
            }

            // Eliminar registro de base de datos
            imagenReporteRepository.delete(imagen);

            Map<String, String> response = new HashMap<>();
            response.put("mensaje", "Imagen eliminada exitosamente");
            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}
