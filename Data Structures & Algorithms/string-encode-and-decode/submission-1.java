class Solution {
    public String encode(List<String> strs) {
        StringBuilder builder = new StringBuilder();
        for (String s : strs) {
            builder.append(s.length()).append('#').append(s);
        }
        return builder.toString();
    }

    public List<String> decode(String str) {
        List<String> decoded_strs = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int hashIndex = str.indexOf('#', i);
            int length = Integer.parseInt(str.substring(i, hashIndex));
            i = hashIndex + 1;
            decoded_strs.add(str.substring(i, i + length));
            i += length;
        }

        return decoded_strs;
    }
}