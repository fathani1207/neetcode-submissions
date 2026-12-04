class Solution {
    public boolean isPalindrome(String s) {
        if (s.isEmpty()) {
            return true;
        }
        int start = 0;
        int end = s.length() - 1;
        String st = s.toLowerCase();
        while (start < end) {
            while (start < end && !Character.isLetterOrDigit(st.charAt(start))) {
                ++start;
            }
            while (start < end && !Character.isLetterOrDigit(st.charAt(end))) {
                --end;
            }
            if (start > end) {
                break;
            }

            if (st.charAt(start) != st.charAt(end)) {
                return false;
            }

            ++start;
            --end;
        }

        return true;
    }
}