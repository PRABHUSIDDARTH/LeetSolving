class Solution {
    public int longestSubarray(int[] nums) {
        int i=0,j=0;
        int n=nums.length;
        int count=0, one=0;
        while(j<n){
            if(nums[j]==0)count++;
            while(count>1){
                if(nums[i++]==0)count--;
            }
            one = Math.max(one,j-i);
            j++;
        }
        return one;        
    }
}