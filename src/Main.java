import com.google.gson.Gson;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        Gson gson = new Gson();

        Set<String> seen = new HashSet<>();
        Map<String, Integer> scores = new HashMap<>();

        for (int i = 0; i < 10; i++) {

            System.out.println("Polling: " + i);

            String json = ApiService.getData(i);
            ApiResponse response = gson.fromJson(json, ApiResponse.class);

            for (Event e : response.events) {

                String key = e.roundId + "_" + e.participant;

                if (!seen.contains(key)) {
                    seen.add(key);

                    scores.put(e.participant,
                        scores.getOrDefault(e.participant, 0) + e.score);
                }
            }

            Thread.sleep(6000); // mandatory delay
        }

        // Print leaderboard
        System.out.println("\nLeaderboard:");

        scores.entrySet()
                .stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .forEach(entry ->
                    System.out.println(entry.getKey() + " : " + entry.getValue())
                );

        // Total score
        int total = scores.values().stream().mapToInt(Integer::intValue).sum();
        System.out.println("\nTotal Score: " + total);
        ApiService.submitLeaderboard(scores);
    }
}