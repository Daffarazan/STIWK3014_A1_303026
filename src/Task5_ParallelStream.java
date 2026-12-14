import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Task5_ParallelStream {

    public static void main(String[] args) {
        Map<String, String> registrations = Task3_ConcurrentMap.buildRegistrations();
        Map<String, Long> countPerCourse = new ConcurrentHashMap<>();

        System.out.println("TASK 5: PARALLEL STREAM ANALYSIS");
        System.out.println("Total registrations: " + registrations.size());

        System.out.println("\nThreads used during processing:");
        registrations.values().parallelStream().distinct().forEach(course -> {
            long count = registrations.values().parallelStream()
                    .filter(c -> c.equals(course))
                    .count();
            countPerCourse.put(course, count);
            System.out.println("[" + Thread.currentThread().getName() + "] " + course + " counted");
        });

        System.out.println("\nStudents registered per course:");
        countPerCourse.forEach((course, count) -> System.out.println(course + " : " + count));

        Map.Entry<String, Long> top = countPerCourse.entrySet().parallelStream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow();
        System.out.println("\nMost popular course: " + top.getKey() + " (" + top.getValue() + " students)");
    }
}
