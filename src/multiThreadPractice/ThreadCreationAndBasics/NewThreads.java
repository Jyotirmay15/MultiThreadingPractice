package multiThreadPractice.ThreadCreationAndBasics;

public class NewThreads implements Runnable{
    @Override
    public void run() {
        System.out.println("Thread Name is: " + Thread.currentThread().getName()
        + " Thread state: " + Thread.currentThread().getState());
    }
}
