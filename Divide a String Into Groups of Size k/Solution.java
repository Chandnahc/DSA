class Solution {
    public String[] divideString(String s, int k, char fill) {
        int n = s.length();
        String[] res = new String[n%k==0 ? n/k : (n/k) + 1];
        char[] ch = s.toCharArray();
        int i=1;
        char[] c = new char[k];
        int j=0;
        for(;i<=res.length*k;i++){
            c[j++] = i<=n ? ch[i-1]:fill;
            if(i%k==0){
                res[(i/k)-1] = new String(c);
                j=0;
            }
        }
        return res;
    }
}