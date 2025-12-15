package com.vini.multithread.topic.syncronization;



class Counter {
    private volatile boolean running = true;

    public void stop() {
        running = false;
    }

    public void start() {
        Thread t = new Thread(() -> {
            while (running) {
                System.out.println("Running...");
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println("Stopped.");
        });
        t.start();
    }
}

public class VolatileCounter {
    public void main() throws InterruptedException {
        Counter counter = new Counter();
        counter.start();

        Thread.sleep(600); // Let it run briefly
        counter.stop();    // Then stop the thread
    }
}
