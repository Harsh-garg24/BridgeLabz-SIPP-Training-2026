/** LeetCode 221 - Maximal Square. */
public class MaximalSquare {
    public int maximalSquare(char[][] matrix) {
        if (matrix == null || matrix.length == 0) return 0;
        int[] dp = new int[matrix[0].length + 1];
        int largestSide = 0;
        for (int row = 1; row <= matrix.length; row++) {
            int diagonal = 0;
            for (int col = 1; col <= matrix[0].length; col++) {
                int above = dp[col];
                if (matrix[row - 1][col - 1] == '1') {
                    dp[col] = 1 + Math.min(diagonal, Math.min(dp[col], dp[col - 1]));
                    largestSide = Math.max(largestSide, dp[col]);
                } else dp[col] = 0;
                diagonal = above;
            }
        }
        return largestSide * largestSide;
    }
}
