class Shared {
    boolean dataReady = false;

    synchronized void produce() throws InterruptedException {
        System.out.println("Producing...");
        Thread.sleep(5000);
        dataReady = true;
        notify(); // Wake up waiting thread
    }

    synchronized void consume() throws InterruptedException {
        while (!dataReady) {
            wait(); // Wait until notified
        }
        System.out.println("Consuming...");
    }
}

