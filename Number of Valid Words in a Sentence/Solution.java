class Solution {
    public int countValidWords(String sentence) {
        char[] ch = sentence.toCharArray();
        int i=-1;
        int ans = 0;
        while(i<ch.length){
            int j = i+1;
            int countDig = 0;
            int countHyp = 0;
            int countPun = 0;
            int hypIdx = -1;
            int punIdx = -1;
            while(j<ch.length && ch[j]!=' '){
                char c = ch[j];
                if (c >= '0' && c <= '9') {
                    countDig++;
                } 
                else if (c == '-') {
                    countHyp++;
                    hypIdx = j;
                } 
                else if (c == '!' || c == '.' || c == ',') {
                    countPun++;
                    punIdx = j;
                }  
                j++;
            }
            if(j-i>1 && countDig==0 && countHyp<2 && countPun<2){
                if(punIdx==-1 || punIdx==j-1){
                    if(countHyp==1){
                        if(hypIdx>i+1 && hypIdx<j-1){
                            char a = ch[hypIdx-1];
                            char b = ch[hypIdx+1];
                            if(a>='a' && a<='z' && b>='a' && b<='z') ans++;
                        }
                    }else{
                        ans++;
                    }
                }
            }
            i=j;
        }
        return ans;
    }
}