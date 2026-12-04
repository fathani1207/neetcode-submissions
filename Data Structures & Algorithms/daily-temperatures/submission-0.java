class Solution {
    public int[] dailyTemperatures(int[] temps) {
        int n = temps.length;
        int[] result = new int[n];
        result[n-1] = 0;
        for(int i = 0; i < n - 1; i++){
            int max = temps[i];
            for(int j = i + 1; j < n; j++){
                if(max > temps[j] && j < n - 1){
                    continue;
                } else if (max < temps[j]){
                    result[i] = j - i;
                    break;
                } else if(max > temps[j] && j == n - 1){
                    result[i] = 0;
                    break;
                }
            }
        }

        return result;
    }
}
