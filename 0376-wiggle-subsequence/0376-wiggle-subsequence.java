class Solution {
    public int wiggleMaxLength(int[] nums) {
        // int up = 1;
        // int down = 1;
        // for(int i=1;i<nums.length;i++){
        //     if(nums[i]>nums[i-1]){
        //         up=down+1;
        //     }
        //     else if(nums[i]<nums[i-1]){
        //         down = up + 1;
        //     }
        // }
        // return Math.max(up,down);
        if (nums.length < 2) return nums.length;

        int prevDiff = nums[1] - nums[0];
        int count = (prevDiff != 0) ? 2 : 1;

        for (int i = 2; i < nums.length; i++) {
            int diff = nums[i] - nums[i - 1];
            if ((diff > 0 && prevDiff <= 0) || (diff < 0 && prevDiff >= 0)) {
                count++;
                prevDiff = diff;
            }
        }
        return count;
    }
}