package com.example.CloudinaryService.DTO;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FileResponse {

    private String url;

    private String publicId;

    private String originalFileName;
}