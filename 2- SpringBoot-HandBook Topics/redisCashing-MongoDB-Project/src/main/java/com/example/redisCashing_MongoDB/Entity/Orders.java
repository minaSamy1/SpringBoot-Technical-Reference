package com.example.redisCashing_MongoDB.Entity;


import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.annotation.Collation;
import org.springframework.data.mongodb.core.mapping.Document;

import java.io.Serializable;

@Document(collection = "Orders")

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Orders  implements Serializable {
    @Transient
    public static final String SEQUENCE_NAME = "orders_sequence";
    @Id
    private int rno;

    private String orderName ;

    private int orderPrice;



}
