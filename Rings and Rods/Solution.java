class Solution {
    public int countPoints(String rings) {
        int n = rings.length();
        if(n/2 < 3) return 0;
        int[][] freq = new int[10][3];
        for(int i=1;i<n;i+=2){
            char c = rings.charAt(i-1);
            freq[rings.charAt(i)-'0'][c=='R'?0:c=='G'?1:2]=1;
        }
        int ans = 0;
        for(int i=0;i<10;i++){
            if(freq[i][0]+freq[i][1]+freq[i][2]==3) ans++;
        }
        return ans;
    }
}