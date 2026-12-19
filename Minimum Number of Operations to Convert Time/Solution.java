class Solution {
    public int convertTime(String current, String correct) {
        int h1 = ((int)(current.charAt(0)-'0')*10 + (int)(current.charAt(1)-'0'))*60;
        h1 += (int)(current.charAt(3)-'0')*10 + (int)(current.charAt(4)-'0');
        int h2 = ((int)(correct.charAt(0)-'0')*10 + (int)(correct.charAt(1)-'0'))*60;
        h2 += (int)(correct.charAt(3)-'0')*10 + (int)(correct.charAt(4)-'0');
        int diff = h2-h1;
        int ans = diff/60;
        diff = diff%60;
        ans += diff/15;
        diff = diff%15;
        ans += diff/5;
        diff = diff%5;
        return ans+diff;
    }
}