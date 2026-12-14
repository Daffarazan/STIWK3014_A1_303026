import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Task3_ConcurrentMap {

    static final String[] COURSES = {
        "STIWK3014", "STIA1113", "STIV3013", "STID3014", "STIN3044", "STIW3054"
    };

    static Map<String, String> buildRegistrations() {
        Map<String, String> map = new ConcurrentHashMap<>();
        for (int i = 1; i <= 50; i++) {
            map.put("S" + (300000 + i), COURSES[i % 7 % COURSES.length]);
        }
        return map;
    }

    public static void main(String[] args) {
        Map<String, String> registrations = buildRegistrations();

        System.out.println("TASK 3: CONCURRENT MAP (ConcurrentHashMap)");
        System.out.println("Total records added: " + registrations.size());

        System.out.println("\nCourse registered by S300005: " + registrations.get("S300005"));

        System.out.println("\nUpdate S300005 to STIV3013, old course: "
                + registrations.replace("S300005", "STIV3013"));
        System.out.println("Course registered by S300005 now: " + registrations.get("S300005"));

        System.out.println("\nput(S300001, STIN3044) again, old value: "
                + registrations.put("S300001", "STIN3044"));
        System.out.println("Size is still: " + registrations.size());

        System.out.println("\nDoes S300020 exist? " + registrations.containsKey("S300020"));
        System.out.println("Does S399999 exist? " + registrations.containsKey("S399999"));

        System.out.println("\nRemove S300050, removed course: " + registrations.remove("S300050"));
        System.out.println("Does S300050 exist now? " + registrations.containsKey("S300050"));

        System.out.println("\nAll registrations (" + registrations.size() + "):");
        registrations.forEach((id, course) -> System.out.println(id + " -> " + course));
    }
}
