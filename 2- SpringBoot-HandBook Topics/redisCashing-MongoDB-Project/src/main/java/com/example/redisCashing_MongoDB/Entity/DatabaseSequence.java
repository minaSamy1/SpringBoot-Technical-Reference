package com.example.redisCashing_MongoDB.Entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document()
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatabaseSequence {


    @Id
    private String id ;
    private Integer seq ;
}
