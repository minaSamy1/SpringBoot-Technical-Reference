package com.example.redisCashing_MongoDB.differents;


class Counter {
    int count = 0;

    public  void increment() {

        count++;
    }


    public int get() {
        return this.count;
    }

}

public class RaceConditionDemo {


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
