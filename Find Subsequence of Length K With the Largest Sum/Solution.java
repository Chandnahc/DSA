class Solution {
    public int[] maxSubsequence(int[] nums, int k) {
        int[] arr = Arrays.copyOf(nums,nums.length);
        Arrays.sort(arr);
        int n = nums.length;
        int[] freq = new int[arr[n-1]-arr[n-k]+1];
        int start = arr[n-k];
        for(int i=n-k;i<n;i++){
            freq[arr[i]-start]++;
        }
        int[] ans = new int[k];
        int j = 0;
        for(int i=0;i<n;i++){
            if(nums[i]>=start){
                if(freq[nums[i]-start]>0){
                    ans[j++] = nums[i];
                    freq[nums[i]-start]--;
                }
            }
        }
        return ans;
    }
}