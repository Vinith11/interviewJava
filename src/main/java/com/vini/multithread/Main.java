package com.vini.multithread;


import com.vini.multithread.topic.threads.*;
import com.vini.multithread.topic.syncronization.CounterSyncBlocks;
import com.vini.multithread.topic.syncronization.CounterSyncMethod;
import com.vini.multithread.topic.syncronization.CounterSyncStatic;
import com.vini.multithread.topic.syncronization.ProcessSynchronization;
import com.vini.multithread.topic.syncronization.VolatileCounter;
import com.vini.multithread.topic.threads.CategoryRunnable;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello");

        Thread t1 = new CookThread("Jane");
        t1.start();
        Thread priopt1 = t1.currentThread();
        System.out.println("Priority of thread 1: " + priopt1);



        // ways to sync
        CategoryRunnable cr = new CategoryRunnable(1, "Snacks");
        Thread t2 = new Thread(cr);
        t2.start();
        Thread t3 = new Thread(new CategoryRunnable(2, "Soup"));
        t3.start();

        CounterSyncMethod c1 = new CounterSyncMethod();
        c1.main();

        CounterSyncBlocks c2 = new CounterSyncBlocks();
        c2.main();


        CounterSyncStatic c3 = new CounterSyncStatic();
        c3.main();

        //types of sync
        ProcessSynchronization p1 = new ProcessSynchronization();
        p1.main();

        // Volatile keyword
        VolatileCounter vc = new VolatileCounter();
        vc.main();


    }
}


