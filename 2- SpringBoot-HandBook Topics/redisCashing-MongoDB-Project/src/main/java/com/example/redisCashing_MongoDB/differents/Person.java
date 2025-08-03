package com.example.redisCashing_MongoDB.differents;

import java.util.List;

public class Person {


    private String name ;
    private List<String> phones;

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", phones=" + phones +
                '}';
    }

    public Person(String name , int age) {
        this.age = age;
        this.name = name;
        this.phones = phones;
    }

    public void setAge(int age) {
        this.age = age;
    }

    private int age ;

    public Person(String name, List<String> phones) {
        this.name = name;
        this.phones = phones;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getPhones() {
        return phones;
    }

    public void setPhones(List<String> phones) {
        this.phones = phones;
    }
}
