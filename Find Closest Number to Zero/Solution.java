class Solution {
    public int findClosestNumber(int[] nums) {
        int ans = nums[0];
        for(int i:nums){
            int j = Math.abs(i);
            int n = Math.abs(ans);
            if(j<n) ans = i;
            else if(j==n) ans = ans<0 ? i:ans;
        }
        return ans;
    }
}