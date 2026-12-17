package INDIVIDUALASSIGNMENT;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class ConcurrentMapParallelStream {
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
        courseRecords.put("S013", "CS102");
        courseRecords.put("S014", "CS103");
        courseRecords.put("S015", "CS104");
        courseRecords.put("S016", "CS105");
        courseRecords.put("S017", "CS101");
        courseRecords.put("S018", "CS102");
        courseRecords.put("S019", "CS102");
        courseRecords.put("S020", "CS103");
        courseRecords.put("S021", "CS104");
        courseRecords.put("S022", "CS105");
        courseRecords.put("S023", "CS101");
        courseRecords.put("S024", "CS102");
        courseRecords.put("S025", "CS103");
        courseRecords.put("S026", "CS104");
        courseRecords.put("S027", "CS105");
        courseRecords.put("S028", "CS101");
        courseRecords.put("S029", "CS102");
        courseRecords.put("S030", "CS103");
        courseRecords.put("S031", "CS104");
        courseRecords.put("S032", "CS105");
        courseRecords.put("S033", "CS101");
        courseRecords.put("S034", "CS102");
        courseRecords.put("S035", "CS103");
        courseRecords.put("S036", "CS104");
        courseRecords.put("S037", "CS105");
        courseRecords.put("S038", "CS101");
        courseRecords.put("S039", "CS102");
        courseRecords.put("S040", "CS103");
        courseRecords.put("S041", "CS104");
        courseRecords.put("S042", "CS105");
        courseRecords.put("S043", "CS101");
        courseRecords.put("S044", "CS102");
        courseRecords.put("S045", "CS103");
        courseRecords.put("S046", "CS104");
        courseRecords.put("S047", "CS105");
        courseRecords.put("S048", "CS101");
        courseRecords.put("S049", "CS102");
        courseRecords.put("S050", "CS103");

        System.out.println("\n--- Parallel Stream ---");

        System.out.println("\n--- Count the number of students registered for each course ---");
        var totals = courseRecords.values().parallelStream().collect(Collectors.groupingByConcurrent(course -> course, Collectors.counting()));
        System.out.println(totals);

        System.out.println("\n--- Most Popular Course ---");
        totals.entrySet().parallelStream().max(Map.Entry.<String, Long>comparingByValue().thenComparing(Map.Entry.comparingByKey())).ifPresent( e -> System.out.println(e.getKey() + " : " + e.getValue()));

        System.out.println("\n--- Parallel Stream ---");
        courseRecords.values().parallelStream().forEach(course -> System.out.println(Thread.currentThread().getName() + " processing " + course ));
    }
}
