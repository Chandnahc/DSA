class Solution {
    public int countElements(int[] nums) {
        int max = nums[0];
        int min = nums[0];
        int countMax = 1;
        int countMin = 1;
        for(int j=1;j<nums.length;j++){
            int i=nums[j];
            if(i>max){
                max = i;
                countMax = 1;
            }else if(i==max) countMax++;

            if(i<min){
                min = i;
                countMin = 1;
            }else if(i==min) countMin++;
        }
        return max==min ? 0 : nums.length - countMax - countMin;
    }
}