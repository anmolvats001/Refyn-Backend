package com.example.CloudinaryService.Controller;

import com.example.CloudinaryService.DTO.FileResponse;
import com.example.CloudinaryService.Service.CloudinaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class CloudinaryController {

    private final CloudinaryService cloudinaryService;

    @PostMapping("/upload")
    public ResponseEntity<FileResponse> upload(
            @RequestParam MultipartFile file,
            @RequestParam(defaultValue = "documents") String folder
    ) throws IOException {

        Map result = cloudinaryService.upload(file, folder);

        FileResponse response = new FileResponse(
                result.get("secure_url").toString(),
                result.get("public_id").toString(),
                file.getOriginalFilename()
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(
            @RequestParam String publicId
    ) throws IOException {

        cloudinaryService.delete(publicId);

        return ResponseEntity.ok().build();
    }
}