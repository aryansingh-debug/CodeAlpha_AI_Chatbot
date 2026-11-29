
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class ChatService {

    public String getResponse(String message) {

        try {
            String apiKey = System.getenv("GEMINI_API_KEY");

            if (apiKey == null || apiKey.isBlank()) {
                return "API key not found.";
            }

            String jsonMessage = message
                    .replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r");

            String requestBody =
                    "{\"contents\":[{\"parts\":[{\"text\":\""
                    + jsonMessage + "\"}]}]}";

            HttpClient client = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(20))
                    .build();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(
                    "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent"))
                    .header("Content-Type", "application/json")
                    .header("x-goog-api-key", apiKey)
                    .timeout(Duration.ofSeconds(60))
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            if (response.statusCode() != 200) {
                return "API Error (" + response.statusCode()
                        + "): " + response.body();
            }

            return extractText(response.body());

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    private String extractText(String json) {

        String key = "\"text\"";
        int position = json.indexOf(key);

        if (position == -1) {
            return "No AI response found.";
        }

        position = json.indexOf(':', position + key.length());

        if (position == -1) {
            return "Invalid AI response.";
        }

        position++;

        while (position < json.length()
                && Character.isWhitespace(json.charAt(position))) {
            position++;
        }

        if (position >= json.length() || json.charAt(position) != '"') {
            return "Invalid response format.";
        }

        position++;

        StringBuilder result = new StringBuilder();
        boolean escaped = false;

        for (int i = position; i < json.length(); i++) {

            char c = json.charAt(i);

            if (escaped) {

                switch (c) {
                    case 'n': result.append('\n'); break;
                    case 'r': result.append('\r'); break;
                    case 't': result.append('\t'); break;
                    case '"': result.append('"'); break;
                    case '\\': result.append('\\'); break;
                    case 'b': result.append('\b'); break;
                    case 'f': result.append('\f'); break;
                    default: result.append(c);
                }

                escaped = false;

            } else if (c == '\\') {

                escaped = true;

            } else if (c == '"') {

                return result.toString();

            } else {

                result.append(c);
            }
        }

        return "Could not read AI response.";
    }
}
