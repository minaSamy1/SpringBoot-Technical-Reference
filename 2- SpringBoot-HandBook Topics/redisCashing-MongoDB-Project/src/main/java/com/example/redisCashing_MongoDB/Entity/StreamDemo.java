package com.example.redisCashing_MongoDB.Entity;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamDemo {

    public static void main(String[] args) {



        List<String> myList= Arrays.asList("Mina","Marco","Sevo","Malak") ;
        Stream<String> myStream= myList.stream();

        myStream.forEach(System.out::println);



        List<Integer> List=Arrays.asList(1,2,3,5,4,6,7,8,9,10);
        Stream<Integer> stream = List.stream();
        stream.filter(c-> c % 2 == 0).forEach(System.out::println);

        int sum =stream.filter(c-> c % 2 == 0).mapToInt(n->n).sum() ;

        System.out.println(" Sum of even number "+sum);
    }
}
