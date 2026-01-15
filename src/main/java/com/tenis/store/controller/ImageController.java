package com.tenis.store.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/images")
@CrossOrigin(origins = "*")//permite probar desde el frontend
public class ImageController {
    
    @Value("${upload.path}")
    private String uploadPath;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadImage(@RequestParam("file") MultipartFile file){

        try{
            //ruta donde se guardara el archivo
            Path folder = Paths.get(uploadPath);

            if (!Files.exists(folder)){
                Files.createDirectories(folder);
            }

            //guardar archivo
            Path filePath = folder.resolve(file.getOriginalFilename());
            file.transferTo(filePath.toFile());

            return ResponseEntity.ok("Imagen guardada: " + file.getOriginalFilename());
        }catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Error al guardar la imagen");
        }

    }
}
