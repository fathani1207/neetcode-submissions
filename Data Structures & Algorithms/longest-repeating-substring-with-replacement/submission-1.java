class Solution {
    public int characterReplacement(String s, int k) {

        int maxlen = Integer.MIN_VALUE;

        int[] freq = new int[26];

        int l = 0;

        int maxfreq = 0;
        for (int r = 0; r < s.length(); r++) {
            char ch = s.charAt(r);
            freq[ch - 'A']++;
            maxfreq = Math.max(maxfreq, freq[ch - 'A']);
            while (l < s.length() && (r - l + 1) - maxfreq > k) {

                freq[s.charAt(l) - 'A']--;
                l++;
            }
            maxlen = Math.max(maxlen, r - l + 1);
        }
        return maxlen;
    }
}