class Solution {
    public int countHillValley(int[] nums) {
        int ans = 0;
        int l = 0;
        for(int i=1;i<nums.length;i++){
            int j = i;
            while(j<nums.length && nums[j]==nums[i]) j++;
            if(j==nums.length) break;
            if((nums[l]<nums[i] && nums[j]<nums[i]) || (nums[l]>nums[i] && nums[j]>nums[i])) ans++;
            l = j-1;
            i = l;
        }
        return ans;
    }
}