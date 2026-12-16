class KthLargest {
    PriorityQueue<Integer> pq = new PriorityQueue<>();
    PriorityQueue<Integer> maxPq = new PriorityQueue<>();
    int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        for (int i : nums) {
            pq.offer(i);
            maxPq.offer(i);
            if (maxPq.size() > k) {
                maxPq.poll();
            }
        }
    }

    public int add(int val) {
        pq.offer(val);
        maxPq.offer(val);
        if (maxPq.size() > k) {
            maxPq.poll();
        }
        return maxPq.peek();
    }
}
