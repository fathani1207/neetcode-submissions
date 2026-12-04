class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        int valid = 1;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '[') {
                stack.push(s.charAt(i));
            } else {
                if (stack.isEmpty()) {
                    valid = 0;
                } else {
                    char c = stack.peek();
                    if (c != transform(s.charAt(i))) {
                        valid = 0;
                    } else {
                        stack.pop();
                    }
                }
            }
        }

        return (valid == 1 && stack.isEmpty());
    }

    public char transform(char c){
        switch(c){
            case ')': return '(';
            case '}' : return '{';
            case ']' : return '[';
            default : return ' ';
        }
    }
}