package com.gws.project_crew_management.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Component
@Slf4j
public class FileUtils {

    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    public String saveFile(MultipartFile file, String subDirectory) {
        try {
            Path directory = Paths.get(uploadDir, subDirectory);
            if (!Files.exists(directory)) {
                Files.createDirectories(directory);
            }

            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename != null ? originalFilename.substring(originalFilename.lastIndexOf(".")) : "";
            String fileName = UUID.randomUUID().toString() + extension;

            Path filePath = directory.resolve(fileName);
            Files.write(filePath, file.getBytes());

            log.info("File saved successfully: {}", filePath.toString());
            return subDirectory + "/" + fileName;
        } catch (IOException e) {
            log.error("Failed to save file", e);
            throw new RuntimeException("Failed to save file", e);
        }
    }
}