class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String s : strs){
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String st = new String(chars);
            map.putIfAbsent(st,new ArrayList<>());
            map.get(st).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
