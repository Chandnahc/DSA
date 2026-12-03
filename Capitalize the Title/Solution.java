class Solution {
    public String capitalizeTitle(String title) {
        // StringBuilder sb = new StringBuilder("");
        String[] arr = title.split(" ");
        for(int i=0;i<arr.length;i++){
            if(arr[i].length()>2){
                arr[i] = arr[i].substring(0, 1).toUpperCase() + arr[i].substring(1).toLowerCase();
            }else{
                arr[i] = arr[i].toLowerCase();
            }
        }
        return String.join(" ", arr);
    }
}