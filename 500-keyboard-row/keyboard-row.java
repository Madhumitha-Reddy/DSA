import java.util.*;

class Solution {
    public String[] findWords(String[] words) {
        String[] rows = {"qwertyuiop", "asdfghjkl", "zxcvbnm"};
        List<String> result = new ArrayList<>();

        for (String word : words) {
            String lower = word.toLowerCase(Locale.ROOT);

            for (String row : rows) {
                boolean valid = true;

                for (int i = 0; i < lower.length(); i++) {
                    if (row.indexOf(lower.charAt(i)) == -1) {
                        valid = false;
                        break;
                    }
                }

                if (valid) {
                    result.add(word);
                    break;
                }
            }
        }

        return result.toArray(new String[0]);
    }
}