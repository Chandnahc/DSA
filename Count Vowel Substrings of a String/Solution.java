class Solution {
    int[] freq = new int[26];
    public int countVowelSubstrings(String word) {
        char[] ch = word.toCharArray();
        int ans = 0;
        for(int i=0;i<ch.length;i++){
            if(isVowel(ch[i])){
                int j = i+1;
                while(j<ch.length && isVowel(ch[j])) j++;
                if(j-i < 5) i = j;
                else{
                    int l = j-5;
                    for(int k = i;k<=l;k++){
                        int m = k;
                        while(m<j){
                            freq[ch[m]-'a']++;
                            if(checkVowelPresent()) ans++;
                            m++;
                        }
                        clearFreqArr();
                    }
                    i=j;
                }
            }
        }
        return ans;
    }

    public void clearFreqArr(){
        freq['a'-'a'] = 0;
        freq['e'-'a'] = 0;
        freq['i'-'a'] = 0;
        freq['o'-'a'] = 0;
        freq['u'-'a'] = 0;
    }

    public boolean checkVowelPresent(){
        return freq['a'-'a']>0 && freq['e'-'a']>0 && freq['i'-'a']>0 && freq['o'-'a']>0 && freq['u'-'a']>0;
    }

    public boolean isVowel(char c){
        return c=='a' || c=='e' || c=='i' || c=='o' || c=='u';
    }
}