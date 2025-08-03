package com.example.redisCashing_MongoDB.differents;

import java.util.concurrent.atomic.AtomicInteger;

class Counter2 {
    AtomicInteger count = new AtomicInteger() ;

    public  void increment() {

        count.incrementAndGet();
    }


    public int get() {
        return  count.get();
    }

}
public class AtomicDemo {


    public static void main(String[] args) throws InterruptedException {


        Counter counter = new Counter();
        Runnable runnable = () -> {
            for (int i = 0; i < 1000; i++) {

                counter.increment();

            }
        };

        Thread t1 = new Thread(runnable);
        Thread t2 = new Thread(runnable);

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println(" Final Result " + counter.get());


    }
}
