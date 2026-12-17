package INDIVIDUALASSIGNMENT;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentMap {
    public static void main() {
        ConcurrentHashMap<String, String> courseRecords = new ConcurrentHashMap<>();

        courseRecords.put("S001", "CS101");
        courseRecords.put("S002", "CS102");
        courseRecords.put("S003", "CS103");
        courseRecords.put("S004", "CS104");
        courseRecords.put("S005", "CS105");
        courseRecords.put("S006", "CS101");
        courseRecords.put("S007", "CS102");
        courseRecords.put("S008", "CS103");
        courseRecords.put("S009", "CS104");
        courseRecords.put("S010", "CS105");
        courseRecords.put("S011", "CS101");
        courseRecords.put("S012", "CS102");
        courseRecords.put("S013", "CS103");
        courseRecords.put("S014", "CS104");
        courseRecords.put("S015", "CS105");
        courseRecords.put("S016", "CS101");
        courseRecords.put("S017", "CS102");
        courseRecords.put("S018", "CS103");
        courseRecords.put("S019", "CS104");
        courseRecords.put("S020", "CS105");
        courseRecords.put("S021", "CS101");
        courseRecords.put("S022", "CS102");
        courseRecords.put("S023", "CS103");
        courseRecords.put("S024", "CS104");
        courseRecords.put("S025", "CS105");
        courseRecords.put("S026", "CS101");
        courseRecords.put("S027", "CS102");
        courseRecords.put("S028", "CS103");
        courseRecords.put("S029", "CS104");
        courseRecords.put("S030", "CS105");
        courseRecords.put("S031", "CS101");
        courseRecords.put("S032", "CS102");
        courseRecords.put("S033", "CS103");
        courseRecords.put("S034", "CS104");
        courseRecords.put("S035", "CS105");
        courseRecords.put("S036", "CS101");
        courseRecords.put("S037", "CS102");
        courseRecords.put("S038", "CS103");
        courseRecords.put("S039", "CS104");
        courseRecords.put("S040", "CS105");
        courseRecords.put("S041", "CS101");
        courseRecords.put("S042", "CS102");
        courseRecords.put("S043", "CS103");
        courseRecords.put("S044", "CS104");
        courseRecords.put("S045", "CS105");
        courseRecords.put("S046", "CS101");
        courseRecords.put("S047", "CS102");
        courseRecords.put("S048", "CS103");
        courseRecords.put("S049", "CS104");
        courseRecords.put("S050", "CS105");

        System.out.println("\n--- Retrieve S044 ---");
        System.out.println(courseRecords.get("S044"));

        System.out.println("\n--- Updating S037 ---");
        System.out.println("From CS105 to CS103: " + courseRecords.replace("S037", "CS103"));
        System.out.println(courseRecords.get("S037"));

        System.out.println("\n--- Check whether S022 exists");
        System.out.println("Does S022 exists?: " + courseRecords.containsKey("S022"));

        System.out.println("\n--- Remove S050 ---");
        System.out.println(courseRecords.remove("S050"));
        System.out.println(courseRecords.get("S050"));

        System.out.println("\n--- Display All Records ---");
        System.out.println(courseRecords);


    }
}
