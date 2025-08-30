package com.example.MongoDB.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "post")
@Getter
@Setter
public class Post {

    @Id
    private String id;

    private String text;

    @Field(name = "image_data")
    private byte[] imageData;

}
