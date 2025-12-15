package com.vini.multithread.topic.syncronization;

class CounterMethod{

    // Shared variable
    private int c = 0;

    // Synchronized method to increment counter
    public synchronized void inc(){
        c++;

    }

    // Synchronized method to get counter value
    public synchronized int get(){
        return c;

    }
}

class MyThread extends Thread{
    private CounterMethod counterMethod;

    public MyThread(CounterMethod counterMethod){
        this.counterMethod = counterMethod;
    }

    @Override
    public void run() {
        for(int i=0;i<1000000;i++){
            counterMethod.inc();
        }
    }
}

public class CounterSyncMethod{

    public void main(){

        // Shared resource
        CounterMethod cnt = new CounterMethod();

        MyThread t1 = new MyThread(cnt);
        MyThread t2 = new MyThread(cnt);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Counter Methd: " + cnt.get());
    }
}