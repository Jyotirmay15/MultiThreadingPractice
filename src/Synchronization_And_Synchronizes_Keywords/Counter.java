package Synchronization_And_Synchronizes_Keywords;

public class Counter {

    private int count;

    public synchronized void increment() {
        count++;
        //Use this type of synchronized block if only a certain part of the method is to be made synchronized
//        synchronized (this) {
//            count++;
//        }
    }

    public int getCount() {
        return count;
    }
}
