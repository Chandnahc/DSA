class Solution {
    public List<Integer> intersection(int[][] nums) {
        List<Integer> l = new ArrayList<>();
        int i = 1;
        for(int m:nums[0]){
            l.add(m);
        }
        List<Integer> n = new ArrayList<>();
        while(i<nums.length){
            for(int j:l){
                for(int k=0;k<nums[i].length;k++){
                    if(j==nums[i][k]){
                        n.add(j);
                        break;
                    }
                }
            }
            l=n;
            n = new ArrayList<Integer>();
            i++;
        }
        Collections.sort(l);
        return l;
    }
}