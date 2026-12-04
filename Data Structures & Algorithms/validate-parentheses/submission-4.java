class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        if(s.charAt(0) == ')' || s.charAt(0) == '}' || s.charAt(0) == ']'){
            return false;
        }

        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '['){
                stack.add(s.charAt(i));
            } else {
                char c = trans(s.charAt(i));
                if(stack.isEmpty()){
                    stack.add(c);
                } else {
                    if(stack.peek() == c){
                        stack.pop();
                    } else {
                        stack.add(c);
                    }
                }
            }
        }
        return stack.isEmpty() ? true : false;
    }

    private char trans(char c){
        return switch (c) {
            case ')' -> '(';
            case '}' -> '{';
            case ']' -> '[';
            default -> throw new IllegalStateException("Unexpected value: " + c);
        };
    }
}
