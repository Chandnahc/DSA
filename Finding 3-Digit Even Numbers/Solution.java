class Solution {
    public int[] findEvenNumbers(int[] digits) {
        Set<Integer> s = new TreeSet<>();
        // Arrays.sort(digits);
        boolean[] arr = new boolean[10];
        int n = digits.length;
        for(int i=0;i<n;i++){
            if(arr[digits[i]]) continue;
            if(digits[i]%2==0){
                for(int j=0;j<n;j++){
                    if(digits[j]==0 || j==i) continue;
                    int temp = digits[j]*100 + digits[i];
                    for(int k=0;k<n;k++){
                        if(k==j || k==i) continue;
                        s.add(temp+digits[k]*10);
                    }
                }
            }
            arr[digits[i]] = true;
        }
        int[] ans = new int[s.size()];
        int i=0;
        for(Integer j:s){
            ans[i++] = j;
        }
        return ans;
    }
}