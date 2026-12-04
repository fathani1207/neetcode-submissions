class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String s : strs){
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String st = new String(chars);
            if(map.containsKey(st)){
                map.get(st).add(s);
            } else {
                List<String> list = new ArrayList<>();
                list.add(s);
                map.put(st, list);
            }
        }

        return new ArrayList<>(map.values());
    }
}
