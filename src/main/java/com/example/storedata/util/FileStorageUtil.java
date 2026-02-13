package com.example.storedata.util;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Component
public class FileStorageUtil {


    private static final String UPLOAD_DIR = "C:/Users/adksa/Downloads/images/";



    public FileStorageUtil() throws IOException {
        Files.createDirectories(Paths.get(UPLOAD_DIR));
    }

    // Generate unique filename
    public String generateUniqueFilename(String originalFilename) {
        String extension = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }
        return UUID.randomUUID() + extension;
    }

    // Save file
    public String saveFile(MultipartFile file) throws IOException {
        String filename = generateUniqueFilename(file.getOriginalFilename());
        Path targetPath = Paths.get(UPLOAD_DIR).resolve(filename);
        Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);
        return filename;
    }

    // Load file
    public byte[] loadFile(String filename) throws IOException {
        Path filePath = Paths.get(UPLOAD_DIR).resolve(filename);
        return Files.exists(filePath) ? Files.readAllBytes(filePath) : null;
    }

    // Delete file
    public void deleteFile(String filename) throws IOException {
        if (filename != null) {
            Files.deleteIfExists(Paths.get(UPLOAD_DIR).resolve(filename));
        }
    }

    public boolean exists(String filename) {
        return Files.exists(Paths.get(UPLOAD_DIR).resolve(filename));
    }
}