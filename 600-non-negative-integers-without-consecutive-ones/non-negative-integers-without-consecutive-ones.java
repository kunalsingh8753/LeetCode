import java.util.Arrays;
class Solution {
    public int findIntegers(int n) {
        String bin = Integer.toBinaryString(n);
        int len = bin.length();
        int[][][] dp = new int[len][2][2];
        for (int[][] mat : dp) {
            for (int[] row : mat) {
                Arrays.fill(row, -1);
            }
        }
        return solve(0, 1, 0, bin, dp);
    }
    int solve(int idx, int tight, int prev, String bin, int[][][] dp) {
        if (idx == bin.length()) return 1;
        if (dp[idx][tight][prev] != -1) return dp[idx][tight][prev];
        int ub = (tight == 1) ? (bin.charAt(idx) - '0') : 1;
        int ans = 0;
        for (int bit = 0; bit <= ub; bit++) {
            if (prev == 1 && bit == 1) continue;
            int nextTight = (tight == 1 && bit == ub) ? 1 : 0;
            ans += solve(idx + 1, nextTight, bit, bin, dp);
        }
        return dp[idx][tight][prev] = ans;
    }
}