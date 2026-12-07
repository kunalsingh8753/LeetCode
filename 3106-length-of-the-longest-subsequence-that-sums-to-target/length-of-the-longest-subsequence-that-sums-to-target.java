
class Solution {
    public int subsetSum(int i, int[] nums, int target, int[][] dp) {
        if(i == nums.length) {
            if(target == 0) return 0;
            return -100000;
        }
        if(dp[i][target] != -1) return dp[i][target];
        int skip = subsetSum(i+1, nums, target, dp);
        int pick = -100000;
        if(target >= nums[i]) {
            pick = 1 + subsetSum(i+1, nums, target-nums[i], dp);
        }
        return dp[i][target] = Math.max(pick, skip);
    }
    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        int[] arr = nums.stream().mapToInt(Integer::intValue).toArray();
        int[][] dp = new int[arr.length][target+1];
        for(int i = 0; i < arr.length; i++) {
            Arrays.fill(dp[i], -1);
        }
        int ans = subsetSum(0, arr, target, dp);
        if(ans < 0) return -1;
        return ans;
    }
}
