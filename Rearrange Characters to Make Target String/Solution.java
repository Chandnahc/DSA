class Solution {
    public int rearrangeCharacters(String s, String target) {
        int[] freqs = new int[26];
        int[] freqt = new int[26];
        for(char c:s.toCharArray()){
            freqs[c-'a']++;
        }

        for(char c:target.toCharArray()){
            freqt[c-'a']++;
        }

        int ans = 100;
        for(int i=0;i<26;i++){
            if(freqt[i]==0) continue;
            ans = Math.min(ans,freqs[i]/freqt[i]);
            if(ans==0) break;
        }
        return ans;
    }
}