import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Task2_ConcurrentSet {

    public static void main(String[] args) {
        Set<String> courseCodes = ConcurrentHashMap.newKeySet();

        System.out.println("TASK 2: CONCURRENT SET");

        String[] codes = {"STIWK3014", "STIA1113", "STIV3013", "STID3014", "STIN3044", "STIW3054"};
        for (String code : codes) {
            System.out.println("Add " + code + " -> " + courseCodes.add(code));
        }

        System.out.println("\nAdding duplicates:");
        System.out.println("Add STIWK3014 again -> " + courseCodes.add("STIWK3014"));
        System.out.println("Add STIA1113 again  -> " + courseCodes.add("STIA1113"));

        System.out.println("\nUnique course codes: " + courseCodes);
        System.out.println("Total unique course codes: " + courseCodes.size());

        System.out.println("\nDoes STID3014 exist? " + courseCodes.contains("STID3014"));
        System.out.println("Does STIX9999 exist? " + courseCodes.contains("STIX9999"));

        System.out.println("\nRemove STIW3054 -> " + courseCodes.remove("STIW3054"));
        System.out.println("Course codes after removal: " + courseCodes);
        System.out.println("Total unique course codes: " + courseCodes.size());
    }
}
