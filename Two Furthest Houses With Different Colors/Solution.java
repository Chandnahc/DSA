class Solution {
    public int maxDistance(int[] colors) {
        int n = colors.length;
        int l = 0;
        int max = 0;
        for(int i=0;i<n;i++){
            for(int j=n-1;j>i;j--){
                if(colors[j]!=colors[i]) max = Math.max(max,j-i);
            }
        }
        return max;
        // return maxDist(colors,l,n-1);
        // int h = n-1;
        // while(l<=h){
        //     if(colors[l]!=colors[h]){
        //         return h-l;
        //     }else if(colors[l] == colors[l+1]){
                
        //     }
        // }
    }

    private int maxDist(int[] colors,int l,int r){
        if(l==r) return 0;
        if(colors[l]!=colors[r]) return r-l;
        return Math.max(maxDist(colors,l+1,r),maxDist(colors,l,r-1));
    }
}