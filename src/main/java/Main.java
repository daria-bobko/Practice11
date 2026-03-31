import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.*;

public class Main {
    public static void main(String[] args) {

        List<Book> books = List.of(
                new Book("Clean Code", "Robert Martin", 2008, List.of("clean", "practice", "java")),
                new Book("Effective Java", "Joshua Bloch", 2018, List.of("java", "best", "api")),
                new Book("Modern Java", "Nicolai Parlog", 2020, List.of("java", "streams", "records")),
                new Book("Java Concurrency", "Brian Goetz", 2006, List.of("concurrency", "java"))
        );

        List<Sale> sales = List.of(
                new Sale("a@ex.com", "Tea", 120),
                new Sale("b@ex.com", "Cake", 200),
                new Sale("a@ex.com", "Tea", 120),
                new Sale("c@ex.com", "Coffee", 150),
                new Sale("b@ex.com", "Cake", 200)
        );

        System.out.println("---TASK 1---");
        List<String> titles = books.stream()
                .filter(b -> b.year() > 2015)
                .map(b -> b.title().toUpperCase())
                .sorted()
                .limit(3)
                .toList();
        System.out.println("Filtered books: " + titles);


        System.out.println("---TASK 2---");
        List<String> bookTags = books.stream()
                .flatMap(b -> b.tags().stream())
                .distinct()
                .sorted()
                .toList();
        System.out.println("Tags: " + bookTags);

        Map<String, Long> tagFrequency =
                books.stream()
                        .flatMap(b -> b.tags().stream())
                        .collect(groupingBy(
                                tag -> tag,
                                counting()
                        ));
        System.out.println("Tag frequency: " + tagFrequency);


        int N = 3;
        List<Map.Entry<String, Long>> topTags =
                tagFrequency.entrySet()
                        .stream()
                        .sorted(Comparator.comparing(Map.Entry<String, Long>::getValue).
                                reversed()
                                .thenComparing(Map.Entry::getKey))
                        .limit(N)
                        .toList();
        System.out.println("Top " + N + " tags : " + topTags);

        System.out.println("---TASK 3---");
        Map<String, Integer> revenueByProduct =
                sales.stream()
                        .collect(toMap(
                                Sale::product,
                                Sale::cents,
                                Integer::sum
                        ));

        System.out.println("Revenue by products : " + revenueByProduct);

        Map<String, Long> transactionsByCustomer =
                sales.stream()
                        .collect(groupingBy(
                                Sale::customerEmail,
                                counting()
                        ));

        System.out.println("Amount of transactions by customer: " + transactionsByCustomer);


        System.out.println("---TASK 4---");
        List<Result> results = List.of(
                new Success("done1"),
                new Failure("fail1"),
                new Success("done2"),
                new Failure("fail2")
        );

        long successCount = results.stream()
                .filter(r -> r instanceof Success)
                .count();

        long failureCount = results.stream()
                .filter(r -> r instanceof Failure)
                .count();

        System.out.println("Amount of Success : " + successCount);
        System.out.println("Amount of Failure : " + failureCount);

        List<String> failureMessages =
                results.stream()
                        .filter(r -> r instanceof Failure)
                        .map(r -> ((Failure) r).message())
                        .toList();

        System.out.println("Failure messages : " + failureMessages);

        System.out.println("---TASK 5---");
        Map<Boolean, List<Book>> recentVsOld =
                books.stream()
                        .collect(Collectors.partitioningBy(b -> b.year() > 2015));

        System.out.println(" <2015 : " + recentVsOld.get(false) + "\n >2015 : " + recentVsOld.get(true));

        System.out.println("---TASK 6---");
        Map<String, Integer> revenueSorted =
                sales.stream()
                        .collect(Collectors.toMap(
                                Sale::product,
                                Sale::cents,
                                Integer::sum,
                                TreeMap::new
                        ));

        System.out.println("Sorted revenue by TreeMap: " + revenueSorted);

    }
}