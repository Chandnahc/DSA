class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int i=0;
        int ans = 0;
        while(tickets[k]>0){
            if(tickets[i]>0){
                tickets[i]--;
                ans++;
                if(tickets[i]==0 && i==k) return ans;
            }
            i++;
            if(i==tickets.length) i=0;
        }
        return ans;
    }
}