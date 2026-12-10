import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class CarQueue {

    private Queue<Integer> queue = new LinkedList<>();
    private Random random = new Random();

    public CarQueue() {
        for (int i = 0; i < 6; i++) {
            queue.add(random.nextInt(4));
        }
    }

    public void addToQueue() {
        class QueueRunnable implements Runnable {
            public void run() {
                try {
                    while (true) {
                        synchronized (queue) {
                            queue.add(random.nextInt(4));
                        }
                        Thread.sleep(1000);
                    }
                } catch (InterruptedException e) {
                }
            }
        }

        Runnable r = new QueueRunnable();
        Thread t = new Thread(r);
        t.start();
    }

    public Integer deleteQueue() {
        synchronized (queue) {
            return queue.poll();
        }
    }
}