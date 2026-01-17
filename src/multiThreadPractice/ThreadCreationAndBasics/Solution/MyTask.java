package multiThreadPractice.ThreadCreationAndBasics.Solution;

class MyTask implements Runnable {
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName()
                + " | State inside run(): "
                + Thread.currentThread().getState());
    }
}
