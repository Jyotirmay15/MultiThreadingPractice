public class MyThread extends Thread{

    MyThread(String threadName) {
        super(threadName);
    }

    @Override
    public void run() {
        System.out.println("Hello from thread");
        for(int i=0;i<5;i++) {
            System.out.println(Thread.currentThread().getName() +
                    " - Priority: " + Thread.currentThread().getPriority());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
        MyThread thread = new MyThread("MyNewThread");
        thread.setPriority(Thread.MIN_PRIORITY);
        thread.start();
    }
}
