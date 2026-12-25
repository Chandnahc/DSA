class Solution {
    public int divisorSubstrings(int num, int k) {
        String s = ""+num;
        char[] ch = s.toCharArray();
        int temp = 0;
        int ans = 0;
        for(int i=0;i<=ch.length-k;i++){
            for(int j=0;j<k;j++){
                temp = temp*10 + (int)(ch[i+j]-'0');
            }
            if(temp!=0 && num%temp==0) ans++;
            temp = 0;
        }
        return ans;
    }
}