class Solution {
    public void sortColors(int[] nums) {
        if(nums.length==1) return;

        // bubble sort
        int n = nums.length;
        for(int i=0;i<n;i++){
            for(int j=1;j<n;j++){
                if(nums[j]<nums[j-1]){
                    int temp = nums[j];
                    nums[j] = nums[j-1];
                    nums[j-1] = temp;
                }
            }
        }

        //insertion sort
        // int n = nums.length;
        // int i=1;
        // while(i<n){
        //     int j = i-1;
        //     while(j>=0 && nums[j]>nums[j+1]){
        //         int temp = nums[j+1];
        //         nums[j+1] = nums[j];
        //         nums[j] = temp;
        //         j--;
        //     }
        //     i++;
        // }   

        //selection sort
        // int n = nums.length;
        // int l = 0;
        // while(l<n){
        //     int idx = l;
        //     int min = nums[l];
        //     for(int i=l+1;i<n;i++){
        //         if(nums[i]<min){
        //             min = nums[i];
        //             idx = i;
        //         }
        //     }
        //     int temp = nums[l];
        //     nums[l] = nums[idx];
        //     nums[idx] = temp;
        //     l++;
        // }     

        //counting sort
        // int min = nums[0];
        // int max = nums[0];
        // for(int i:nums){
        //     min = Math.min(min,i);
        //     max = Math.max(max,i);
        // }
        // int[] freq = new int[max-min+1];
        // for(int i:nums){
        //     freq[i-min]++;
        // }
        // int n = nums.length;
        // int[] temp = new int[n];
        // int prev = 0;
        // for(int i=0;i<freq.length;i++){
        //     freq[i] += prev;
        //     prev = freq[i];
        // }
        // for(int i=n-1;i>=0;i--){
        //     temp[freq[nums[i]-min]-1] = nums[i];
        //     freq[nums[i]-min]--;
        // }
        // for(int i=0;i<n;i++){
        //     nums[i] = temp[i];
        // }


        //quick sort
        // int n = nums.length;
        // int pivot = 0;
        // int l = pivot+1;
        // int r = n-1;
        // while(l<r){
        //     if(nums[l]>nums[pivot] && nums[pivot]>nums[r]){
        //         int temp = nums[l];
        //         nums[l] = nums[r];
        //         nums[r] = temp;
        //         l++;
        //         r--;
        //     }
        //     if(nums[l]<=nums[pivot]) l++;
        //     if(nums[r]>=nums[pivot]) r--;
        // }
        // int idx = Math.min(r,l);
        // int temp = nums[idx];
        // nums[idx] = nums[pivot];
        // nums[pivot] = temp;
        // sort(nums[0...min-1]);
        // sort(nums[pivot+1,n-1]);


        //merge sort
        //radix sort

    }
}