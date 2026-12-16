class Solution {
    public String encode(List<String> strs) {
        StringBuilder builder = new StringBuilder();
        for (String s : strs) {
            builder.append(s.length());
            builder.append("#");
            builder.append(s);
        }
        return builder.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int i = 0;
        System.out.println(str);
        while (i < str.length()) {
            int hashIndex = str.indexOf('#', i);
            int length = Integer.parseInt(str.substring(i, hashIndex));
            i = hashIndex + 1;
            list.add(str.substring(i, i + length));
            i += length;
        }

        return list;
    }
}