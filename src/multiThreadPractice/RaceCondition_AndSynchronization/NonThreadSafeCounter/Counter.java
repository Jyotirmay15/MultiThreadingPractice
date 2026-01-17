package multiThreadPractice.RaceCondition_AndSynchronization.NonThreadSafeCounter;

public class Counter {
    int count = 0;

    public void increment(int val) {
        this.count += val;
    }

    public int getCount() {
         return this.count;
    }
}
