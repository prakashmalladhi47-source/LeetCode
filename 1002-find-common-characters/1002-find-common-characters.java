import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> commonChars(String[] words) {
        int[] minFreq = new int[26];
        // Initialize with a large number so the first word sets the baseline
        for (int i = 0; i < 26; i++) {
            minFreq[i] = Integer.MAX_VALUE;
        }

        for (String word : words) {
            int[] charCount = new int[26];
            for (int i = 0; i < word.length(); i++) {
                charCount[word.charAt(i) - 'a']++;
            }
            // Keep the minimum count seen so far for each letter
            for (int i = 0; i < 26; i++) {
                if (charCount[i] < minFreq[i]) {
                    minFreq[i] = charCount[i];
                }
            }
        }

        List<String> result = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            String letter = String.valueOf((char) ('a' + i));
            for (int count = 0; count < minFreq[i]; count++) {
                result.add(letter);
            }
        }

        return result;
    }
}