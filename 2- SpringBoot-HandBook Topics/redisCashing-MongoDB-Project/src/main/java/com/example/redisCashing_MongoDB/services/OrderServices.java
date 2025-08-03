package com.example.redisCashing_MongoDB.services;


import com.example.redisCashing_MongoDB.Entity.DatabaseSequence;
import com.example.redisCashing_MongoDB.Entity.Orders;
import com.example.redisCashing_MongoDB.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.core.annotation.Order;


import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import javax.print.DocFlavor;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static org.springframework.data.mongodb.core.FindAndModifyOptions.options;
import static org.springframework.data.mongodb.core.query.Criteria.where;
import static org.springframework.data.mongodb.core.query.Query.query;

@Service
public class OrderServices implements Serializable {

    @Autowired
    private OrderRepository repository;
    @Autowired
    private MongoOperations mongoOperations;


    public Orders createOrder(Orders order) {


        order.setRno(generateSequence("orders_sequence"));

        return repository.save(order);

    }

    @Cacheable(cacheNames = "orders", key = "#root.methodName")
    public List<Orders> getOrders() {
        System.out.println(" enter Method Get Orders>>>>>>");

        return repository.findAll();
    }

    @Cacheable(cacheNames = "orders", key = "#id")
    ///  orders.78
    public Orders getOrders(int id) {
        System.out.println(" enter Method Get Orders ID>>>>>>");
        Optional<Orders> order = repository.findById(id);

        if (order.isPresent()) {

            return order.get();

        }

        return null;
    }
    //   @CacheEvict(cacheNames = "orders", key = "#id")  ///  it will remove orders:78   but till now if call getOrders
    //   @CacheEvict(cacheNames = "orders", key = "getOrders")         // so we need to also remove all List of Orders because it will have removed item

    ///  so we can't write both as seperated we will collect all
//    @Caching(evict = {
//
//            @CacheEvict(cacheNames = "orders", key = "#id") ,
//            @CacheEvict(cacheNames = "orders", key = "'getOrders'")
//    })
    @CacheEvict(cacheNames = "orders", allEntries = true)   // here it's detele and cahced valye start with Orders
    public boolean deleteOrders(int id) {
        System.out.println(" enter Method deleteOrders  ID>>>>>>");
        Optional<Orders> order = repository.findById(id);

        if (order.isPresent()) {
            repository.deleteById(id);

            return true;
        }
        return false;
    }


//    @CachePut(cacheNames = "orders",key = "#id")   // here it's detele and cahced valye start with Orders
//    @CacheEvict(cacheNames = "orders",key = "'getOrders'")


    @Caching(evict = {@CacheEvict(cacheNames = "orders", key = "'getOrders'")},
            put = {@CachePut(cacheNames = "orders", key = "#id")})
    public Orders updateOrder(int id, String name) {
        System.out.println(" enter Method deleteOrders  ID>>>>>>");
        Optional<Orders> order = repository.findById(id);

        if (order.isPresent()) {
            Orders updateorder = order.get();
            updateorder.setOrderName(name);


            return repository.save(updateorder);
        }
        return null;
    }

    public Integer generateSequence(String seqName) {

        DatabaseSequence counter = mongoOperations.findAndModify(query(where("_id").is(seqName)),
                new Update().inc("seq", 1), options().returnNew(true).upsert(true),
                DatabaseSequence.class);


        return !Objects.isNull(counter) ? counter.getSeq() : 1;

    }



    String s1="Hello";

    String s2=s1.concat("world");    /// create it in Heap Momery

    String s3 =s1.concat("world").intern();   // it will create it in string pool

    String s4=" Hello world";



}
