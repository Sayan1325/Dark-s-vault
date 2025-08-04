public class WaitNotifyExample {
    public static void main(String[] args) {
        Shared shared = new Shared();

        Thread producer = new Thread(() -> {
            try {
                Thread.sleep(1000);
                shared.produce();
            } catch (InterruptedException ignored) {}
        });

        Thread consumer = new Thread(() -> {
            try {
                shared.consume();
            } catch (InterruptedException ignored) {}
        });

        consumer.start();
        producer.start();

    }
}
