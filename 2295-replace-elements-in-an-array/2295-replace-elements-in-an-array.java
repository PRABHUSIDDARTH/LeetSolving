class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> al = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            al.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int idx = al.get(operations[i][0]);
            nums[idx]=operations[i][1];
            al.remove(operations[i][0]);
            al.put(operations[i][1],idx);
        }
        return nums;
    }
}