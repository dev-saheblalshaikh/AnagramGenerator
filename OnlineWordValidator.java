import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class OnlineWordValidator {

    // FAST CHECK
    public static boolean isValidEnglishWord(String word) {

        try {

            URL url =
                    new URL("https://api.dictionaryapi.dev/api/v2/entries/en/" + word);

            HttpURLConnection conn =
                    (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            return conn.getResponseCode() == 200;

        } catch (Exception e) {
            return false;
        }
    }

    // SLOW CHECK ONLY FOR VALID WORDS
    public static WordDefinition getDefinition(String word) {

        try {

            URL url =
                    new URL("https://api.dictionaryapi.dev/api/v2/entries/en/" + word);

            HttpURLConnection conn =
                    (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            if (conn.getResponseCode() != 200)
                return null;

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(conn.getInputStream()));

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null)
                response.append(line);

            String json = response.toString();

            String pos =
                    extractValue(json, "\"partOfSpeech\":\"");

            String def =
                    extractValue(json, "\"definition\":\"");

            return new WordDefinition(word, pos, def);

        } catch (Exception e) {
            return null;
        }
    }

    private static String extractValue(String text,
                                       String key) {

        int start = text.indexOf(key);

        if (start == -1)
            return null;

        start += key.length();

        int end = text.indexOf("\"", start);

        if (end == -1)
            return null;

        return text.substring(start, end);
    }
}