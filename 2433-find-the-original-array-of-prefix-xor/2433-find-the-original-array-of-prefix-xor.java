class Solution {
    public int[] findArray(int[] pref) {
        int[] dp = new int[pref.length];
        dp[0]=pref[0];
        for(int i=1;i<pref.length;i++){
            dp[i]=pref[i-1]^pref[i];
        }
        return dp;

    }
}