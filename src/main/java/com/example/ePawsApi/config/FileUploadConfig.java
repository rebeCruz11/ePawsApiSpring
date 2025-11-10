package com.example.ePawsApi.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class FileUploadConfig implements WebMvcConfigurer {

    @Value("${upload.path:uploads/reportes}")
    private String uploadPath;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Configurar para servir archivos desde la carpeta uploads
        Path uploadDir = Paths.get(uploadPath).toAbsolutePath().normalize();
        String uploadPathAbsolute = uploadDir.toUri().toString();
        
        registry.addResourceHandler("/uploads/reportes/**")
                .addResourceLocations(uploadPathAbsolute);
    }
}
