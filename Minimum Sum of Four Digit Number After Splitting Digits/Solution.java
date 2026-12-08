class Solution {
    public int minimumSum(int num) {
        int a = num%10;
        int b = (num%100 - a)/10;
        int c = (num%1000 - b - a)/100;
        int d = (num%10000 - c - b - a)/1000;
        int[] freq = new int[10];
        freq[a]++;
        freq[b]++;
        freq[c]++;
        freq[d]++;
        int l = 0;
        int r = 9;
        while(freq[l]==0) l++;
        while(freq[r]==0) r--;
        int ans = l*10 + r;
        freq[l]--;
        freq[r]--;
        while(freq[l]==0) l++;
        while(freq[r]==0) r--;
        return ans + 10*l + r;
    }
}