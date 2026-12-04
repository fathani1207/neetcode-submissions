class Solution {
    public String encode(List<String> strs) {
        StringBuilder st = new StringBuilder();
        for (String s : strs) {
            st.append(s.length());
            st.append("#");
            st.append(s);
        }

        return st.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int hashIndex = str.indexOf('#', i);
            int length = Integer.parseInt(str.substring(i, hashIndex));
            i = hashIndex + 1;
            list.add(str.substring(i, i+length));
            i += length;
        }

        return list;
    }
}