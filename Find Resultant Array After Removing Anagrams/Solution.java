class Solution {
    public List<String> removeAnagrams(String[] words) {
        int l = 0;
        int[] freq = new int[26];
        for(char c:words[0].toCharArray()) freq[c-'a']++;
        List<String> ans = new ArrayList<>();
        ans.add(words[l]);
        for(int i=1;i<words.length;i++){
            int[] freq1 = new int[26];
            for(char c:words[i].toCharArray()) freq1[c-'a']++;
            if(words[l].length()==words[i].length()){
                boolean flag = true;
                for(int j=0;j<26;j++){
                    if(freq[j]!=freq1[j]){
                        flag = false;
                        break;
                    }
                }
                if(!flag){
                    l=i;
                    freq = freq1;
                    ans.add(words[i]);
                }
            }else{
                l = i;
                freq = freq1;
                ans.add(words[i]);
            }
        }
        return ans;
    }
}