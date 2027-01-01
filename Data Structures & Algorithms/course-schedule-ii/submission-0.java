class Solution {
    int UNVISITED = 0;
    int VISITING = 1;
    int VISITED = 2;
    Map<Integer, List<Integer>> map;
    List<Integer> list;

    public int[] findOrder(int n, int[][] pre) {
        int[] res = new int[n];
        list = new ArrayList<>();
        if(canFinish(n, pre)){
            for(int i = 0; i < n; i++){
                res[i] = list.get(i);
            }
        } else {
            return new int[]{};
        }
        return res;
    }

    public boolean canFinish(int n, int[][] pre) {
        map = new HashMap<>();
        for (int i = 0; i < pre.length; i++) {
            if (map.containsKey(pre[i][0])) {
                map.get(pre[i][0]).add(pre[i][1]);
            } else {
                List<Integer> res = new ArrayList<>();
                res.add(pre[i][1]);
                map.put(pre[i][0], res);
            }
        }
        int[] state = new int[n];

        for (int i = 0; i < n; i++) {
            if (!dfs(state, i)) {
                return false;
            }
        }

        return true;
    }

    public boolean dfs(int[] state, int i) {
        if (state[i] == VISITED) {
            return true;
        } else if (state[i] == VISITING) {
            return false;
        }
        state[i] = VISITING;
        if (map.containsKey(i)) {
            for (int c : map.get(i)) {
                if (!dfs(state, c)) {
                    return false;
                }
            }
        }

        state[i] = VISITED;
        list.add(i);
        return true;
    }
}