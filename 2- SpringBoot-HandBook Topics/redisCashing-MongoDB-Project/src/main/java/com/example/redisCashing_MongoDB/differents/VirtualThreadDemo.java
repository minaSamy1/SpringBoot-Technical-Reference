package com.example.redisCashing_MongoDB.differents;

public class VirtualThreadDemo {


    public static void main(String[] args) {

        long start = System.currentTimeMillis();
        for (int i = 0 ;i < 1000000; i++) {

               int taskid= i;
            Thread.startVirtualThread(

                    () -> {
                        System.out.println(" Task " + taskid);

                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
            );
//            Thread t = new Thread(
//
//                    () -> {
//                        System.out.println(" Task " + taskid);
//
//                        try {
//                            Thread.sleep(1000);
//                        } catch (InterruptedException e) {
//                            throw new RuntimeException(e);
//                        }
//                    }
////            );
//
//            );
//            t.start();


        }

        long end = System.currentTimeMillis();
        System.out.println("Execution time: " + (end - start) + " ms");
    }
}
