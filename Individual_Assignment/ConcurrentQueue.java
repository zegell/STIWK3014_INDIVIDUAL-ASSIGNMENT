package INDIVIDUALASSIGNMENT;

import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;

public class ConcurrentQueue {
    public static void main(){
        ConcurrentLinkedQueue<String> courseRecords = new ConcurrentLinkedQueue<>();

        courseRecords.offer("CS101");
        courseRecords.offer("CS102");
        courseRecords.offer("CS103");
        courseRecords.offer("CS104");
        courseRecords.offer("CS105");
        courseRecords.offer("CS106");
        courseRecords.offer("CS107");
        courseRecords.offer("CS108");
        courseRecords.offer("CS109");

        System.out.println("\n--- Display First Request ---");
        System.out.println(courseRecords.peek());

        System.out.println("\n--- Process All Requests ---");

        while(!courseRecords.isEmpty()) {
            System.out.println("Processing: " + courseRecords.poll());
        }

        System.out.println("\n--- Check if Queue Empty ---");
        System.out.println(courseRecords.isEmpty());
    }
}
