package com.example.redisCashing_MongoDB.Entity;


import com.fasterxml.jackson.annotation.JsonIgnoreType;
import org.springframework.data.mongodb.core.mapping.FieldName;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

class Company
{
    public Company(String name )
    {

        this.name=name;
    }

    private String name ;

    public void setName(String name) {
        this.name = name;
    }

    public String getName()
    {
          return name;

    }

    private void getMetho()
    {

        System.out.println(" java method invoked ");
    }
}
public class JavaDemo {


    public static void main(String[] args) throws NoSuchFieldException, IllegalAccessException, InvocationTargetException, NoSuchMethodException {


        Company company = new Company("myCamp");
        System.out.println(company.getName());

        Field filed= Company.class.getDeclaredField("name");
        filed.setAccessible(true);
        filed.set(company,"MyCompanyReflection");
        System.out.println(company.getName());


        Method myMethod=Company.class.getDeclaredMethod("getMetho");
        myMethod.setAccessible(true);
        myMethod.invoke(company);
//        // stirng buffer is   Thread-safe   synchronized
//        StringBuffer s = new StringBuffer("Buffer");
//        //capacity() → total space allocated: 6 + 16 = 22
//        s.append("Object");
//        System.out.println(s.length());  // 12
//        System.out.println(s.capacity());  //22
//
//        System.out.println(s.toString());
//
//   // single thread environment
//        // faster than buffer
//        StringBuilder s2= new StringBuilder();
//        System.out.println(s2.length());
//        System.out.println(s2.capacity());
//
//        StringBuffer s3 = new StringBuffer();
//        Thread t1 = new Thread(() -> {
//            for (int i = 0; i <1000; i++) {
//                s2.append("A");
//
//            }
//
//
//        }
//
//
//        );
//
//        Thread t2 = new Thread(  ()->{
//            for( int i=0;i<1000;i++)
//            {
//                s2.append("A");
//
//            }
//
//
//        }
//
//
//        );
//
//        t1.start();
//        t2.start();
//
//        try {
//            t1.join();
//            t2.join();
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//
//
//        System.out.println(" >>>>>>>>>>"+s2.length());











        }
    }

