class Solution {
    public List<String> cellsInRange(String s) {
        List<String> l = new ArrayList<>();
        char c1 = s.charAt(0);
        char r1 = s.charAt(1);
        char c2 = s.charAt(3);
        char r2 = s.charAt(4);
        for(char c = c1;c<=c2;c++){
            for(int i=r1;i<=r2;i++){
                int temp = i-'0';
                l.add(c+""+temp);
            }
        }
        return l;
    }
}