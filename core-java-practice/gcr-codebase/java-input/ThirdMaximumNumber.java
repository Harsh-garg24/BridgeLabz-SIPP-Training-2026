/** LeetCode 414: Third Maximum Number. */
public class ThirdMaximumNumber {
    public static int thirdMax(int[] nums) {
        Long first = null;
        Long second = null;
        Long third = null;
        for (int number : nums) {
            long value = number;
            if (value == (first == null ? Long.MIN_VALUE : first)
                    || value == (second == null ? Long.MIN_VALUE : second)
                    || value == (third == null ? Long.MIN_VALUE : third)) {
                continue;
            }
            if (first == null || value > first) {
                third = second;
                second = first;
                first = value;
            } else if (second == null || value > second) {
                third = second;
                second = value;
            } else if (third == null || value > third) {
                third = value;
            }
        }
        return third == null ? first.intValue() : third.intValue();
    }
}
