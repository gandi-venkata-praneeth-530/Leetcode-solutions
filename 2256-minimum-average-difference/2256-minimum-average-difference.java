class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;
        int n = nums.length;
        for(int x : nums){
            totalSum += x;
        }
        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int minIndex = 0;
        for(int i = 0; i < nums.length; i++){
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;

            long leftAvg = leftSum / (i+1);
            long rightAvg = (i == (n-1)) ? 0 : rightSum / (n-i-1);
            long diff = Math.abs(leftAvg - rightAvg);

            if(diff < minDiff){
                minDiff = diff;
                minIndex = i;
            }
        }
        return minIndex;
    }
}