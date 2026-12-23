class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        Stack<String> stack = new Stack<>();
        int open = 0, close = 0;
        dfs(result, stack, n, open, close);
        return result;
    }

    public void dfs(List<String> result, Stack<String> stack, int n, int open, int close) {
        if (open == close && open == n && close == n) {
            String st = stack.stream().reduce((a, b) -> a + b).orElse("");
            result.add(st);
            return;
        }
        if (open < n) {
            stack.push("(");
            dfs(result, stack, n, open + 1, close);
            stack.pop();
        }
        if (close < open) {
            stack.push(")");
            dfs(result, stack, n, open, close + 1);
            stack.pop();
        }
    }
}
