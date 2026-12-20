
import java.util.HashMap;

public class ValidAnagram {
    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagaram";

        System.out.println(isAnagram(s, t));
    }

    public static boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        // Count character frequencies
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Decrease character frequencies
        for (char ch1 : t.toCharArray()) {
            if (map.containsKey(ch1)) {
                map.put(ch1, map.get(ch1) - 1);
            } else {
                return false;
            }
        }

        // Check whether all frequencies are zero
        for (int value : map.values()) {
            if (value != 0) {
                return false;
            }
        }

        return true;
    }
}
