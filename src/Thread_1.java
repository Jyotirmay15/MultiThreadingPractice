public class Thread_1 {
    public static void main(String[] args) throws InterruptedException {

        Thread_2 world = new Thread_2();
        Thread t2 = new Thread(world);

        t2.start();

        for(int i=0;i<100000;i++) {
            System.out.println("Hello");
        }
    }
}
