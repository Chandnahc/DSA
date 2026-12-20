class Solution {
    public int largestInteger(int num) {
        int temp = num;
        int rev = 0;
        int[] freq = new int[10];
        int count=0;
        while(temp!=0){
            int n = temp%10;
            freq[n]++;
            rev = rev*10 + n;
            temp /= 10;
            count++;
        }
        int lastEven = 8;
        int lastOdd = 9;
        while(lastEven >=0 && freq[lastEven]==0) lastEven -= 2;
        while(lastOdd >=1 && freq[lastOdd]==0) lastOdd -= 2;
        int ans = 0;
        while(rev!=0 || count>0){
            int n = rev%10;
            count--;
            if(n%2==0){
                ans = ans*10 + lastEven;
                freq[lastEven]--;
                while(lastEven >=0 && freq[lastEven]==0) lastEven -= 2;
            }else{
                ans = ans*10 + lastOdd;
                freq[lastOdd]--;
                while(lastOdd >=1 && freq[lastOdd]==0) lastOdd -= 2;
            }
            rev /= 10;
        }
        return ans;
    }
}