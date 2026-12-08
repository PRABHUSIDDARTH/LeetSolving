class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minAv = Long.MAX_VALUE;
        int minId = 0;

        for (int i = 0; i < nums.length; i++) {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;

            int leftCount = i + 1;
            int rightCount = nums.length - leftCount;

            long leftAvg = leftSum / leftCount;
            long rightAvg = rightCount > 0 
                            ? rightSum / rightCount : 0;

            long diff = Math.abs(leftAvg - rightAvg);

            if (minAv > diff) {
                minAv = diff;
                minId = i;
            }
        }

        return minId;
    }
}