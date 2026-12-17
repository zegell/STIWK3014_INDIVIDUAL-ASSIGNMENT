package INDIVIDUALASSIGNMENT;

import java.util.concurrent.CopyOnWriteArraySet;

public class ConcurrentSet {
    public static void main() {
        CopyOnWriteArraySet<String> courseCode = new CopyOnWriteArraySet<>();

        courseCode.add("CS101");
        courseCode.add("CS102");
        courseCode.add("CS103");
        courseCode.add("CS104");
        courseCode.add("CS105");

        System.out.println("\n--- Adding Duplicate Course Code ---");
        courseCode.add("CS104");

        System.out.println("\n--- Display All Course Codes ---");
        System.out.println(courseCode);

        System.out.println("\n--- Check Whether Course Code Exists ---");
        System.out.println("Does CS107 exists?: " + courseCode.contains("CS107"));

        System.out.println("\n--- Remove CS105 ---");
        System.out.println("Removing CS105: " + courseCode.remove("CS105"));
        System.out.println("All course code: " + courseCode);
    }
}
