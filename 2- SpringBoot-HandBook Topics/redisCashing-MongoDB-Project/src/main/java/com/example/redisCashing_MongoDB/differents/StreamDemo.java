package com.example.redisCashing_MongoDB.differents;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo {


    public static void main(String[] args) {


        List<String> mystr = new ArrayList<String>();
        mystr.add("mina");
        mystr.add("samy");
        mystr.stream().map(o -> o.toUpperCase()).forEach(System.out::println);
        // System.out.println(mystream.toList().toString());


        mystr.stream().filter(word -> word.startsWith("m")).forEach(System.out::println);

        ArrayList<Person> perosnList = new ArrayList<>();

        perosnList.add(new Person("mina", Arrays.asList("123", "2323")));
        perosnList.add(new Person("MArco", Arrays.asList("567123", "99988")));


        perosnList.stream().flatMap(person -> person.getPhones().stream())
                .forEach(System.out::println);


        ArrayList<Person> personArrayList = new ArrayList<>();
        personArrayList.add(new Person("mina", 43));
        personArrayList.add(new Person("helana", 10));
        personArrayList.add(new Person("Tota", 23));
        personArrayList.stream().filter(p -> p.getAge() > 10).forEach(System.out::println);


        Stream.generate( new Random():: nextInt).limit(10).skip(8).forEach(System.out::println);


        ArrayList<Person> personArrayLis2t = new ArrayList<>();
        personArrayList.add(new Person("mina", 43));
        personArrayList.add(new Person("helana", 10));
        personArrayList.add(new Person("Tota", 23));
      List<Person> myList=  personArrayLis2t.stream().filter(p -> p.getAge() > 10).collect(Collectors.toList());


       OptionalInt x= personArrayLis2t.stream().filter(person -> person.getAge()>10).min(Integer::compareTo);

    }
}
