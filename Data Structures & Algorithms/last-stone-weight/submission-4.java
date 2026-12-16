class Solution {
    public int lastStoneWeight(int[] stones) {
        int n = stones.length;
        if (n < 1) {
            return 0;
        }
        if (n == 1) {
            return stones[0];
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for (int i = 0; i < n; i++) {
            pq.offer(stones[i]);
        }

        while (pq.size() > 1) {
            int a = pq.poll();
            int b = pq.poll();
            if(b < a){
                pq.offer(Math.abs(a - b));
            }
        }
        if(pq.isEmpty()){
            return 0;
        }
        return pq.peek();
    }
}
