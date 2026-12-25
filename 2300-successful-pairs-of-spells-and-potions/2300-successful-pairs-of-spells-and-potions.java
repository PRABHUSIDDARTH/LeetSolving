class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int[] res = new int[spells.length];
        Arrays.sort(potions);
        for(int i=0;i<spells.length;i++){
            int k=spells[i];
            int low=0;
            int high=potions.length-1;
            while(low<=high){
                int mid = low+(high-low)/2;
                if((long)k*potions[mid]>=success){
                    high=mid-1;
                }
                else{
                    low=mid+1;
                }
            }
            
            res[i]=potions.length-low;
        }
        return res;
    }
}