class Solution {
    public int minMaxGame(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];
        boolean flag = true;
        int j = 0;
        while(true){
            for(int i=0;i<n;i+=2){
                nums[j++] = flag ? Math.min(nums[i],nums[i+1]) : Math.max(nums[i],nums[i+1]);
                flag = !flag;
            }
            if(j==1) break;
            n = j;
            j=0;
            flag = true;
        }
        return nums[0];
    }
}