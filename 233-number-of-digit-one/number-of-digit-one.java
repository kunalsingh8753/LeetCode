class Solution {
    public int countDigitOne(int n) {
        String str = String.valueOf(n);
        int len = str.length();
        int[][][] dp = new int[len][2][len+1];
        for (int[][] mat : dp) {
            for (int[] row : mat) {
                Arrays.fill(row, -1);
            }
        }
        return solve(0, 1, 0, str,dp);
    }
    int solve(int idx, int tight, int one_count, String str,int[][][] dp) {
        if (idx == str.length()) return one_count;
        if (dp[idx][tight][one_count] != -1) return dp[idx][tight][one_count];
        int lb = 0;
        int ub = (tight == 1) ? (str.charAt(idx) - '0') : 9;
        int ans = 0;

        for (int dig = lb; dig <= ub; dig++) {
            int nextTight = (tight == 1 && dig == ub) ? 1 : 0;
            int nextOneCount = one_count + (dig == 1 ? 1 : 0);
            ans += solve(idx + 1, nextTight, nextOneCount, str, dp);
        }

        return dp[idx][tight][one_count] = ans;
    }
}