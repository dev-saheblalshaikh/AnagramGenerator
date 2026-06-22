import java.util.HashSet;
import java.util.Set;

public class AnagramGenerator {

    public static Set<String> generate(String input) {
        Set<String> result = new HashSet<>();
        int len = input.length();

        // only 3 to 5 letter combinations
        for (int i = 3; i <= Math.min(5, len); i++) {
            permute("", input, i, result);
        }

        return result;
    }

    private static void permute(String prefix, String str,
                                int targetLen, Set<String> result) {

        if (prefix.length() == targetLen) {
            result.add(prefix);
            return;
        }

        for (int i = 0; i < str.length(); i++) {

            String newPrefix = prefix + str.charAt(i);

            String remaining =
                    str.substring(0, i) + str.substring(i + 1);

            permute(newPrefix, remaining, targetLen, result);
        }
    }
}