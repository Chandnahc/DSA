class Solution {
    public int findFinalValue(int[] nums, int original) {
        boolean[] arr = new boolean[1001];
        for(int i:nums){
            arr[i] = true;
        }
        while(original<1001 && arr[original]){
            original *= 2;
        }
        return original;
    }
}