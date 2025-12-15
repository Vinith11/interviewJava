package com.vini.multithread.topic.threads;

public class CategoryRunnable implements Runnable{
    String name;
    int id;

    public CategoryRunnable(int id, String name){
        this.id=id;
        this.name=name;
    }

    public void run() {
        System.out.println("Hello " + name);
        System.out.println("Current thread: " + Thread.currentThread().getName());
    }
}