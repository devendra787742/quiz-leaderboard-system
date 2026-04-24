import java.io.*;
import java.net.*;
import java.util.Map;

public class ApiService {

    // 🔹 Existing GET method
    public static String getData(int poll) throws Exception {
        String url = "https://devapigw.vidalhealthtpa.com/srm-quiz-task/quiz/messages?regNo=RA2311051010056&poll=" + poll;

        int retries = 10;

        while (retries > 0) {
            try {
                System.out.println("Trying poll " + poll);

                HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
                conn.setRequestMethod("GET");

                if (conn.getResponseCode() == 200) {
                    BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    StringBuilder response = new StringBuilder();

                    String line;
                    while ((line = br.readLine()) != null) {
                        response.append(line);
                    }

                    return response.toString();
                }

            } catch (Exception e) {
                System.out.println("Retrying...");
            }

            retries--;
            Thread.sleep(5000);
        }

        throw new RuntimeException("Failed after retries");
    }

    
    public static void submitLeaderboard(Map<String, Integer> scores) throws Exception {

        URL url = new URL("https://devapigw.vidalhealthtpa.com/srm-quiz-task/quiz/submit");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        StringBuilder json = new StringBuilder();
        json.append("{\"regNo\":\"RA2311051010056\",\"leaderboard\":[");

        boolean first = true;
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            if (!first) json.append(",");
            json.append("{\"participant\":\"")
                .append(entry.getKey())
                .append("\",\"totalScore\":")
                .append(entry.getValue())
                .append("}");
            first = false;
        }

        json.append("]}");

        OutputStream os = conn.getOutputStream();
        os.write(json.toString().getBytes());

        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        System.out.println("\nSubmission Response:");
        System.out.println(br.readLine());
    }
}