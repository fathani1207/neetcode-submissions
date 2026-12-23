class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return res;
        }
        Map<Character, String> map = new HashMap<>();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");
        dfs(0, res, map, new StringBuilder(), digits);
        return res;
    }

    public void dfs(int index, List<String> res, Map<Character, String> map, StringBuilder curr,
        String digits) {
        if (curr.length() == digits.length()) {
            res.add(curr.toString());
            return;
        }
        String letters = map.get(digits.charAt(index));
        for (char c : letters.toCharArray()) {
            curr.append(c);
            dfs(index + 1, res, map, curr, digits);
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}