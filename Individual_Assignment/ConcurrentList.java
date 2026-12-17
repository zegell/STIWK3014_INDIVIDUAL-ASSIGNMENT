package INDIVIDUALASSIGNMENT;

import java.util.concurrent.CopyOnWriteArrayList;

public class ConcurrentList {
    public static void main() {
        CopyOnWriteArrayList <String> registrations = new CopyOnWriteArrayList<>();
        registrations.add("CS101");
        registrations.add("CS102");
        registrations.add("CS103");
        registrations.add("CS104");
        registrations.add("CS105");
        registrations.add("CS101");
        registrations.add("CS102");
        registrations.add("CS103");
        registrations.add("CS104");
        registrations.add("CS105");
        registrations.add("CS101");
        registrations.add("CS102");
        registrations.add("CS103");
        registrations.add("CS104");
        registrations.add("CS105");
        registrations.add("CS101");
        registrations.add("CS102");
        registrations.add("CS103");
        registrations.add("CS104");
        registrations.add("CS105");
        registrations.add("CS101");
        registrations.add("CS102");
        registrations.add("CS103");
        registrations.add("CS104");
        registrations.add("CS105");
        registrations.add("CS101");
        registrations.add("CS102");
        registrations.add("CS103");
        registrations.add("CS104");
        registrations.add("CS105");
        registrations.add("CS101");
        registrations.add("CS102");
        registrations.add("CS103");
        registrations.add("CS104");
        registrations.add("CS105");
        registrations.add("CS101");
        registrations.add("CS102");
        registrations.add("CS103");
        registrations.add("CS104");
        registrations.add("CS105");
        registrations.add("CS101");
        registrations.add("CS102");
        registrations.add("CS103");
        registrations.add("CS104");
        registrations.add("CS105");
        registrations.add("CS101");
        registrations.add("CS102");
        registrations.add("CS103");
        registrations.add("CS104");
        registrations.add("CS105");

        System.out.println("\n--- Registration Records ---");
        for (String record : registrations) {
            System.out.println(record);
        }

        System.out.println("\n--- Total Registrations ---");
        System.out.println("Total registrations: " + registrations.size());

        System.out.println("\n--- Contains Registrations ---");
        System.out.println("Does registrations contain CS106?: " + registrations.contains("CS106"));

        System.out.println("\n--- Registrations at Index Position 10 ---");
        System.out.println("Registration Record at Index 10: " + registrations.get(10));
    }
}
