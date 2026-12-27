class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[101];
        for(int i:bulbs){
            freq[i]++;
        }
        List<Integer> l = new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(freq[i]!=0 && freq[i]%2==1) l.add(i);
        }
        return l;
    }
}