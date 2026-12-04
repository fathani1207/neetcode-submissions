class Solution {
    public boolean isAnagram(String s, String t) {
        char[] chars = s.toCharArray();
        char[] chart = t.toCharArray();
        Arrays.sort(chars);
        Arrays.sort(chart);
        String ss = new String(chars);
        String st = new String(chart);

        return ss.equals(st);
    }
}
