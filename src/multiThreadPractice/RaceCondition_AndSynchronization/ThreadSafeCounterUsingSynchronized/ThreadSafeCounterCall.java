package multiThreadPractice.RaceCondition_AndSynchronization.ThreadSafeCounterUsingSynchronized;

import multiThreadPractice.RaceCondition_AndSynchronization.ThreadSafeCounterUsingSynchronized.Counter;

public class ThreadSafeCounterCall {
    public static void main(String[] args) throws InterruptedException {
        multiThreadPractice.RaceCondition_AndSynchronization.ThreadSafeCounterUsingSynchronized.Counter counter  = new Counter();
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Thread Name: " + Thread.currentThread().getName());
                for(int i=0;i<100000;i++) {
                    counter.increment(1);
                }
            }
        };

        Thread thread1 = new Thread(runnable, "Thread1");
        Thread thread2 = new Thread(runnable, "Thread2");

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Count: " + counter.getCount());
    }
}
