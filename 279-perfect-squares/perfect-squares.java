class Solution {
    public boolean isPerfect(int n){
        int sq = (int)(Math.sqrt(n));
        return (n==sq*sq);
    }
    public int solve(int n , int[] dp){
        if(isPerfect(n)) return 1;
        int min = n;
        if(dp[n]!=-1) return dp[n];
        for(int i=1;i*i<=n ;i++){
            int count = solve(i*i , dp) + solve(n-i*i,dp);
            min = Math.min(count,min);
        }
        return dp[n] = min; 
    }
    public int numSquares(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
       return solve(n , dp );
}}