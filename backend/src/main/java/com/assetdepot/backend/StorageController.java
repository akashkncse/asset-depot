package com.assetdepot.backend;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api")
public class StorageController {

    private final Path baseDir = Paths.get( "storage");

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(
            @RequestParam("file")MultipartFile file
            ) {
        try {
            if (Files.notExists(baseDir)) {
                Files.createDirectories(baseDir);
            }
        String rawFn = file.getOriginalFilename();
        String sanFn = Paths.get(rawFn).getFileName().toString();

        Path target = baseDir.resolve(sanFn);

        file.transferTo(target.toAbsolutePath().toFile());
        } catch (IOException e) {
            e.printStackTrace();
        }

        return ResponseEntity.ok("Success");
    }
}
