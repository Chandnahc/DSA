class Solution {
    public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        List<Integer> l = new ArrayList<>();
        int last = -1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==key){
                int j = Math.max(i-k,Math.max(last,0));
                if(j==last) j++;
                while(j<nums.length && j<=i+k){
                    l.add(j);
                    j++;
                }
                last = i+k;
            }
        }
        return l;
    }
}