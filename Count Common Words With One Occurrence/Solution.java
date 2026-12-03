class Solution {
    public int countWords(String[] words1, String[] words2) {
        HashMap<String, Integer> m1 = new HashMap<>();
        HashMap<String, Integer> m2 = new HashMap<>();
        for(String i:words1){
            m1.put(i,m1.getOrDefault(i,0)+1);
        }
        for(String i:words2){
            m2.put(i,m2.getOrDefault(i,0)+1);
        }
        int ans = 0;
        for(Map.Entry<String,Integer> i:m1.entrySet()){
            if(i.getValue()==1){
                Integer temp = m2.get(i.getKey());
                if(temp!=null && temp==1) ans++;
            }
        }
        return ans;
    }
}