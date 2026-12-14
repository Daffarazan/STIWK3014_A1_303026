import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class Task4_ConcurrentQueue {

    public static void main(String[] args) {
        Queue<String> requests = new ConcurrentLinkedQueue<>();

        System.out.println("TASK 4: CONCURRENT QUEUE (ConcurrentLinkedQueue)");

        requests.offer("ADD    S300001 STIWK3014");
        requests.offer("ADD    S300002 STIA1113");
        requests.offer("DROP   S300003 STIV3013");
        requests.offer("UPDATE S300004 STID3014 -> STIN3044");
        requests.offer("ADD    S300005 STIW3054");
        System.out.println("Requests in queue: " + requests.size());

        System.out.println("First request waiting (peek): " + requests.peek());
        System.out.println("Queue size after peek: " + requests.size());

        System.out.println("\nProcessing requests:");
        int n = 1;
        while (!requests.isEmpty()) {
            System.out.println("Processing #" + n++ + ": " + requests.poll());
        }

        System.out.println("\nQueue empty? " + requests.isEmpty());
        System.out.println("poll() on empty queue returns: " + requests.poll());
    }
}
