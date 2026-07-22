import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/** LeetCode 451: Sort Characters By Frequency. */
public class SortCharactersByFrequency {
    public static String frequencySort(String text) {
        Map<Character, Integer> frequency = new HashMap<>();
        for (char character : text.toCharArray()) {
            frequency.put(character, frequency.getOrDefault(character, 0) + 1);
        }
        PriorityQueue<Character> queue = new PriorityQueue<>(
                (a, b) -> frequency.get(b) - frequency.get(a));
        queue.addAll(frequency.keySet());

        StringBuilder sorted = new StringBuilder();
        while (!queue.isEmpty()) {
            char character = queue.remove();
            sorted.append(String.valueOf(character).repeat(frequency.get(character)));
        }
        return sorted.toString();
    }
}
