import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String input = sc.nextLine().toLowerCase();
        sc.close();

        // Prevent absurd inputs
        if (input.length() > 7) {
            System.out.println("Maximum 7 letters allowed.");
            return;
        }

        // Generate permutations
        Set<String> generated = AnagramGenerator.generate(input);

        System.out.println("\nGenerated " + generated.size() + " combinations.");
        System.out.println("Checking valid words...\n");

        // Store valid words
        List<String> validWords =
                Collections.synchronizedList(new ArrayList<>());

        // Count discovered words
        AtomicInteger foundCount = new AtomicInteger(0);

        // Thread pool
        ExecutorService executor =
                Executors.newFixedThreadPool(5);

        List<Future<?>> futures =
                new ArrayList<>();


        /*
         * =========================
         * PHASE 1 → FAST VALIDATION
         * =========================
         */

        for (String word : generated) {

            Future<?> future = executor.submit(() -> {

                if (OnlineWordValidator.isValidEnglishWord(word)) {

                    validWords.add(word);

                    int count = foundCount.incrementAndGet();

                    // synchronized console output
                    synchronized (System.out) {
                        System.out.println(
                                " Found #" + count + " _ " + word
                        );
                    }
                }
            });

            futures.add(future);
        }

        // Wait for phase 1 to complete
        for (Future<?> f : futures) {
            try {
                f.get();
            } catch (Exception ignored) {
            }
        }

        executor.shutdown();

        System.out.println(
                "\nFound " + validWords.size() + " valid words."
        );


        /*
         * =========================
         * PHASE 2 → FETCH DEFINITIONS
         * =========================
         */

        System.out.println("\nFetching definitions...\n");

        List<WordDefinition> finalWords =
                new ArrayList<>();

        for (String word : validWords) {

            WordDefinition def =
                    OnlineWordValidator.getDefinition(word);

            if (def != null) {
                finalWords.add(def);
            }
        }

        // Sort alphabetically
        finalWords.sort(
                Comparator.comparing(w -> w.word)
        );


        /*
         * =========================
         * FINAL OUTPUT
         * =========================
         */

        System.out.println(
                "Valid English words with definitions:\n"
        );

        if (finalWords.isEmpty()) {
            System.out.println("No valid words found.");
            return;
        }

        for (WordDefinition word : finalWords) {
            System.out.println(word);
        }
    }
}