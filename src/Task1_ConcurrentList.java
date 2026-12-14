import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Task1_ConcurrentList {

    static final String[] COURSES = {
        "STIWK3014", "STIA1113", "STIV3013", "STID3014", "STIN3044", "STIW3054"
    };

    public static void main(String[] args) {
        List<String> registrations = new CopyOnWriteArrayList<>();

        for (int i = 1; i <= 50; i++) {
            String studentId = "S" + (300000 + i);
            String course = COURSES[i % COURSES.length];
            registrations.add(studentId + " - " + course);
        }

        registrations.add("S300051 - STIWK3014");
        registrations.add("S300052 - STIWK3014");

        System.out.println("TASK 1: CONCURRENT LIST (CopyOnWriteArrayList)");
        System.out.println("\nAll registration records:");
        for (int i = 0; i < registrations.size(); i++) {
            System.out.println((i + 1) + ". " + registrations.get(i));
        }

        System.out.println("\nTotal registration requests: " + registrations.size());

        String search = "S300010 - STIN3044";
        System.out.println("Does \"" + search + "\" exist? " + registrations.contains(search));
        String missing = "S399999 - STIA1113";
        System.out.println("Does \"" + missing + "\" exist? " + registrations.contains(missing));

        System.out.println("Record at index 10: " + registrations.get(10));
    }
}
