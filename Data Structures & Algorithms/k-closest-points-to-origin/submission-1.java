class Pair {
    double key;
    int[] value;

    public Pair(double key, int[] value) {
        this.key = key;
        this.value = value;
    }
}

class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Pair> queue = new PriorityQueue<>((x, y) -> Double.compare(x.key, y.key));
        int n = points.length;
        for (int i = 0; i < n; i++) {
            double x = Math.pow(points[i][0], 2);
            double y = Math.pow(points[i][1], 2);
            double dist = Math.sqrt(x + y);
            queue.offer(new Pair(dist, points[i]));
        }
        int i = 0;
        int[][] result = new int[k][2];
        while (i < k) {
            result[i] = queue.poll().value;
            i++;
        }

        return result;
    }
}
