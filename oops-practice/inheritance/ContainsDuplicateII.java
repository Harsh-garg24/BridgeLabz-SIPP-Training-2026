import java.util.HashMap;
import java.util.Map;

/** LeetCode 219 - Contains Duplicate II. */
public class ContainsDuplicateII {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> lastIndex = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer previous = lastIndex.put(nums[i], i);
            if (previous != null && i - previous <= k) return true;
        }
        return false;
    }
}
