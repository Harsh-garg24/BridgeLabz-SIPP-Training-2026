import java.util.HashMap;
import java.util.Map;

/** LeetCode 1512: Number of Good Pairs. */
public class NumberOfGoodPairs {
    public static int numIdenticalPairs(int[] nums) {
        Map<Integer, Integer> frequencies = new HashMap<>();
        int pairs = 0;
        for (int number : nums) {
            pairs += frequencies.getOrDefault(number, 0);
            frequencies.put(number, frequencies.getOrDefault(number, 0) + 1);
        }
        return pairs;
    }
}
