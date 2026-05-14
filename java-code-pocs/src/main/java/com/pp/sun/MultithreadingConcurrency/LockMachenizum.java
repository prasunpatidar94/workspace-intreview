package com.pp.sun.MultithreadingConcurrency;

import ch.qos.logback.core.joran.conditional.ThenAction;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockMachenizum {
    public static void main(String[] args) throws InterruptedException {

        Account account = new Account();
        Thread task1 = new Thread(() -> account.withdrow(50), "REQ-01");
        Thread task2 = new Thread(() -> account.withdrow(25), "REQ-02");

        task1.start();
        task2.start();
        task1.join();
        task2.join();

        System.out.println("Now you account balance is : " + account.getBalance());
    }
}


class Account {
//    private final Lock lock = new ReentrantLock(); // TODO  it will not help is in stare race case  may be  some thread will not gey chance yo ron
    private final Lock lock = new ReentrantLock(true); // TODO  it will help us to prebent the star race system
    private Integer balance = 100;

    public Integer getBalance() {
        return balance;
    }

    public void withdrow(Integer amount) {
//        lock.lock(); // TODO it will work like synchronization keywork but  it is more flexible to use as our req..!


        try {
//            if (lock.tryLock()) { // TODO this method give the true no lock ot else false
            if (lock.tryLock(3200 , TimeUnit.MILLISECONDS)) { // TODO it will waite for some time to unlock it not unlock then exit without execute logic
                if (balance > amount) {
                    System.out.println(Thread.currentThread().getName() + "Transsection is processing ...!");
                    try {
                        Thread.sleep(1000L);
                        this.balance -= amount;
                        System.out.println(Thread.currentThread().getName() + "debited amount form your account is : " + amount);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    } finally {
                        lock.unlock(); // TODO need to be unlock  of each thread work
                    }
                } else {
                    System.out.println(Thread.currentThread().getName() + "insufficient balance in your account" + balance);
                }
            } else {
                System.out.println(Thread.currentThread().getName() + " could not acquire lock Please try after some time ...!");
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            Thread.currentThread().isInterrupted();
            throw new RuntimeException(e);
        } finally {
//            lock.unlock();
        }
        if (Thread.currentThread().isInterrupted()){
            System.out.println("yjread is entre[yed ");
        }

    }
}
