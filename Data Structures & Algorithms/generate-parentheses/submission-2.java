class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        Stack<String> stack = new Stack<>();
        dfs(n, result, stack, 0, 0);
        return result;
    }
    public void dfs(int n, List<String> res, Stack<String> stack, int open, int closed){
        if(open == closed && open == n && closed == n){
            String st = stack.stream().reduce((a, b) -> a + b).orElse("");
            res.add(st);
            return;
        }
        if(open < n){
            stack.push("(");
            dfs(n, res, stack, open + 1, closed);
            stack.pop();
        }
        if(closed < open){
            stack.push(")");
            dfs(n, res, stack, open, closed + 1);
            stack.pop();
        }
    }
}
