package com.example.redisCashing_MongoDB.differents;

// ThreadLocal : is a special Java class that allows each thread to have its own independent copy of a variable.

//InheritableThreadLocal is a special version of ThreadLocal in Java that allows child threads to inherit the value from their parent thread.

public class DemoThreadLocal {

    static ThreadLocal<String> local = new ThreadLocal<>();
    static ThreadLocal<String> userName = new ThreadLocal<>();
    static InheritableThreadLocal<String> localInhirted = new InheritableThreadLocal<>();

    public static void main(String[] args) {

        Runnable task = () -> {
            userName.set(Thread.currentThread().getName());   //  allows each thread to have its own independent copy of a variable
            System.out.println(" Im Running inside Thread Reading the LocalVariable  defined for each thread: " + userName.get());

        };


        Thread t1 = new Thread(task, "Alice");
        Thread t2 = new Thread(task, "Bob");

        t1.start();
        t2.start();


     //
        local.set("mina");

        localInhirted.set("Mina Inhirted");
        Thread th1 = new Thread(

                () ->
                {


                    System.out.println(" reading the value of Local " + local.get()); // will print null
                    System.out.println(" reading the value of localInhirted " + localInhirted.get()); // will inhirted the defined value variable
                }

        );


       th1.start();


        System.out.println(" Main Method Finished ");


    }
}
