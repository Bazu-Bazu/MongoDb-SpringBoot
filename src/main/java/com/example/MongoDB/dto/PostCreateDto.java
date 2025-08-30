package com.example.MongoDB.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
public class PostCreateDto {

    private String id;
    private String text;
    private MultipartFile imageFile;

}
