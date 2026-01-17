package multiThreadPractice.ThreadCreationAndBasics;

public class NewSingleThread implements Runnable{

    @Override
    public void run() {
        System.out.println("This is a new thread");
    }
}
