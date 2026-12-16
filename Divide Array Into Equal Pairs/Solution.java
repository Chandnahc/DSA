class Solution {
    public boolean divideArray(int[] nums) {
        int n = 0;
        int[] freq = new int[501];
        for(int i:nums){
            freq[i]++;
            if(freq[i]%2==1) n++;
            else n--;
        }
        return n==0;
    }
}