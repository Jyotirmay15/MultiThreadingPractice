package multiThreadPractice.RaceCondition_AndSynchronization.ThreadSafeCounterUsingSynchronized;

public class Counter {
    int count = 0;

    //Locking the entire method
//    public synchronized void increment(int val) {
//        this.count += val;
//    }

    //Locking a code block
    private final Object lock = new Object();
    public void increment(int val) {
        synchronized (lock) {
            this.count += val;
        }
    }

    public int getCount() {
         return this.count;
    }
}
