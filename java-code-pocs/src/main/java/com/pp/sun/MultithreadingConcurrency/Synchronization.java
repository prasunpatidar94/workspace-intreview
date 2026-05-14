package com.pp.sun.MultithreadingConcurrency;



public class Synchronization {
    public static void main(String[] args) throws InterruptedException {


        //TODO if both thread using same resource and tying to do some operation
        // then 100% chances  there is issue in result perfection
        Counter counter = new Counter();
//        Counter counter1 = new Counter();
        MyThread myThreadOne = new MyThread(counter);
        MyThread myThreadTwo = new MyThread(counter);
//        MyThread myThreadTwo = new MyThread(counter1);

        myThreadTwo.start();
        myThreadOne.start();

        myThreadTwo.join();
        myThreadOne.join();

        //TODO we used without both thread working
        // on same time and increated the value without waiting anyone thread finish its work
        // so counter  will not increment properly to over come this issue we have to use synchronization keyword
        System.out.println("Count Without Synchronization :"+counter.getCountWithoutSynchronization());
        //TODO in getCountWithSynchronization() method we are using synchronization keyword bue to this
        // only one thread can access the method and do it's work and finish it's work
        // then only second thread come into and do it's work .
        System.out.println("Count With Synchronization :"+counter.getCountWithSynchronization());
    }
}




class Counter{
    private Integer countWithoutSynchronization= 0;
    private Integer countWithSynchronization= 0;

    public Integer getCountWithoutSynchronization() {
        return countWithoutSynchronization;
    }
    public Integer getCountWithSynchronization() {
        return countWithSynchronization;
    }


    public  void  incrementCountWithoutSynchronization() {
        this.countWithoutSynchronization = this.countWithoutSynchronization+1;
    }
    // TODO #1 Synchronized Method
//    public synchronized void  incrementCountWithSynchronization() {
//        this.countWithSynchronization = this.countWithSynchronization+1;
//    }


    public void  incrementCountWithSynchronization() {
        //TODO #2 Synchronized Block
        synchronized(this){
            this.countWithSynchronization = this.countWithSynchronization+1;
        }
    }
}

class MyThread extends Thread {
    private final Counter counter;

    public MyThread(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            counter.incrementCountWithSynchronization();
            counter.incrementCountWithoutSynchronization();
        }
    }
}

