class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        boolean[] arr1 = new boolean[2001];
        boolean[] arr2 = new boolean[2001];
        for(int i:nums1){
            arr1[i+1000] = true;
        }
        List<Integer> r2 = new ArrayList<>();
        List<Integer> r1 = new ArrayList<>();
        for(int i:nums2){
            if(!arr1[i+1000]){
                r2.add(i);
                arr1[i+1000] = true;
            }
            arr2[i+1000] = true;
        }
        for(int i:nums1){
            if(!arr2[i+1000]){
                r1.add(i);
                arr2[i+1000] = true;
            }
        }
        List<List<Integer>> ans = new ArrayList<>();
        ans.add(r1);
        ans.add(r2);
        return ans;
    }
}