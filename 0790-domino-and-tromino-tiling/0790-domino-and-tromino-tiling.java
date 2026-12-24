class Solution {
    public int numTilings(int n) {
        final long MOD = 1_000_000_007L;
        long[]dp = new long[n+1];
        long[] p = new long[n+1];
        dp[0]=1;
        dp[1]=1;
        p[0]=0;
        p[1]=0;
        for(int i=2;i<=n;i++){
            dp[i] = (dp[i-1] + dp[i-2] + 2*p[i-1]) % MOD;
            p[i] = (dp[i-2] + p[i-1]) % MOD;
        }
        return (int)dp[n];

    }
}