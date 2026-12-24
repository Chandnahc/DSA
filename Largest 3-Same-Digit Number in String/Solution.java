class Solution {
    public String largestGoodInteger(String num) {
        char[] ch = num.toCharArray();
        int i = 1;
        int l = 0;
        int max = -1;
        while(i<ch.length){
            if(ch[l]!=ch[i]){
                if(i-l >= 3){
                    int n = (int)(ch[l]-'0');
                    max = Math.max(max,n);
                    if(max==9) break;
                }
                l=i;
            }
            i++;
        }
        if(i-l>2){
            int n = (int)(ch[l]-'0');
            max = Math.max(max,n);
        }
        return max==-1 ? "":""+max+""+max+""+max;
    }
}