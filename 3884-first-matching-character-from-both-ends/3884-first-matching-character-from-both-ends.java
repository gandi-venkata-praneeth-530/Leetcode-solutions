class Solution {
    public int firstMatchingIndex(String s) {
        int left = 0;
        int right = s.length()-1;
        int ans = Integer.MAX_VALUE;
        while(left<=right){
            if(s.charAt(left) == s.charAt(right)){
                ans = Math.min(ans, left);
                break;
            }
            left++;
            right--;
        }
        return ans == Integer.MAX_VALUE? -1 : ans;
    }
}