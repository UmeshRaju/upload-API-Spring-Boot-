package com.filehandling.uploadapi.service;

import org.springframework.core.io.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.lang.reflect.MalformedParameterizedTypeException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileService {

    private final Path uploadPath;

    public FileService(@Value("${file.upload-dir") String uploadDir) throws IOException {
        this.uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();
        Files.createDirectories(this.uploadPath);
    }

    public String saveFile(MultipartFile file) throws IOException {
        if(file.isEmpty()) {
            throw new IllegalArgumentException("Cannot upload empty file");
        }

        String originalFilename = file.getOriginalFilename();
        String uniqueName = UUID.randomUUID()+ "_" + originalFilename;

        Path target = uploadPath.resolve(uniqueName);

        Files.copy(file.getInputStream(),target, StandardCopyOption.REPLACE_EXISTING);

        return uniqueName;
    }

    public Resource loadFile(String filename) throws MalformedURLException {
        Path file = uploadPath.resolve(filename).normalize();
        UrlResource resource = new UrlResource(file.toUri());

        if(resource.exists()) return resource;
        else throw new RuntimeException("File not found" + filename);

    }


}
