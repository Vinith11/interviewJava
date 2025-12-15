package com.vini.multithread.topic.threads;

public class CookThread extends Thread{
    String name;

    public CookThread(String name){
        this.name=name;
    }

    public void run() {
        try {
            Thread.sleep(2000);
            System.out.println("Hello " + name + " Sleep");
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }
}