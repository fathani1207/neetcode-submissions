class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length() || t.isEmpty()) {
            return "";
        }

        Map<Character, Integer> count = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();

        for (char c : t.toCharArray()) {
            count.put(c, count.getOrDefault(c, 0) + 1);
        }

        int[] res = {-1,-1};
        int min = Integer.MAX_VALUE;
        int have = 0, need = count.size();
        int l = 0;

        for(int r = 0; r < s.length(); r++){
            char c = s.charAt(r);
            window.put(c, window.getOrDefault(c, 0) + 1);
            if(count.containsKey(c) && window.get(c).equals(count.get(c))){
                have++;
            }
            while(have == need){
                int w = r - l + 1;
                if(w < min){
                    min = w;
                    res[0] = l;
                    res[1] = r;
                }
                char cl = s.charAt(l);
                window.put(cl, window.get(cl) - 1);
                if(count.containsKey(cl) && window.get(cl) < count.get(cl)){
                   have--;
                }
                l++;
            }
        }
        return min == Integer.MAX_VALUE ? "" : s.substring(res[0], res[1] + 1);
    }
}