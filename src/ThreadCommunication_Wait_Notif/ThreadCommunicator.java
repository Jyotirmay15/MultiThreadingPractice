package ThreadCommunication_Wait_Notif;

class Producer implements Runnable {

    private SharedBuffer sharedBuffer;

    Producer (SharedBuffer sharedBuffer) {
        this.sharedBuffer = sharedBuffer;
    }

    @Override
    public void run() {
        for(int i=0;i<10;i++) {
            try {
                sharedBuffer.produce(i);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

class Consumer implements Runnable {

    private SharedBuffer sharedBuffer;

    Consumer (SharedBuffer sharedBuffer) {
        this.sharedBuffer = sharedBuffer;
    }

    @Override
    public void run() {
        for(int i=0;i<10;i++) {
            try {
                int value = sharedBuffer.consume();

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

public class ThreadCommunicator {

    public static void main(String[] args) {
        SharedBuffer sharedBuffer = new SharedBuffer();

        Thread thread1 = new Thread(new Producer(sharedBuffer));
        Thread thread2 = new Thread(new Consumer(sharedBuffer));

        thread1.start();
        thread2.start();
    }
}
