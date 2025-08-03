package com.example.redisCashing_MongoDB.repository;

import com.example.redisCashing_MongoDB.Entity.Orders;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface OrderRepository extends MongoRepository<Orders,Integer> {
}
