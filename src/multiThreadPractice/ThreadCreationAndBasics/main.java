package multiThreadPractice.ThreadCreationAndBasics;

public class main {
    public static void main(String[] args) {
        Runnable newThreads = new NewThreads();
        for(int i=0;i<5;i++) {
            Thread t = new Thread(newThreads);
            System.out.println("Thread Name is: " + t.getName()
                    + " Thread state: " + t.getState());
            // run() method that the code that is executed when the thread is run
            // while the thread.start() method is used to move the thread to a RUNNABLE state
            // i.e ready to run and waiting on threads to be available
            t.start();
        }

        createNewThread();
        Thread.currentThread().run();
    }

    private static void createNewThread () {
        Runnable newSingleThread = new NewSingleThread();
        Thread t1 = new Thread(newSingleThread);

        t1.start();

    }
}
