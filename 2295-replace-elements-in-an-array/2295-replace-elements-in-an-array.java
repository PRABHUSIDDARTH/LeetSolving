class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) map.put(nums[i], i);
        for (int[] o : operations) {
            int i = map.get(o[0]);
            nums[i] = o[1];
            map.put(o[1], i);
        }
        return nums;
    }
}