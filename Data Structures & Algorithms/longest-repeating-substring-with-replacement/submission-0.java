class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0;
        int longest = 0;
        int[] arr = new int[26];
        for(int r = 0; r < s.length(); r++){
            int i = (int) s.charAt(r) - 65;
            arr[i]++;
            int max = Arrays.stream(arr).max().getAsInt();
            while((r-l+1) - max > k){
                int j = (int) s.charAt(l) - 65;
                arr[j]--;
                max = Arrays.stream(arr).max().getAsInt();
                l++;
            }
            longest = Math.max(longest, (r - l + 1));
        }
        return longest;
    }
}
