class MedianFinder {
    PriorityQueue<Integer> leftMax;
    PriorityQueue<Integer> rightMin;

    public MedianFinder() {
        leftMax = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        rightMin = new PriorityQueue<>();
    }

    public void addNum(int num) {
        leftMax.offer(num);
        if (!rightMin.isEmpty() && !leftMax.isEmpty()) {
            if (rightMin.peek() < leftMax.peek()) {
                int a = leftMax.poll();
                leftMax.offer(rightMin.poll());
                rightMin.offer(a);
            }
        }
        if (leftMax.size() > rightMin.size() + 1) {
            rightMin.offer(leftMax.poll());
        } else if (leftMax.size() + 1 < rightMin.size()) {
            leftMax.offer(rightMin.poll());
        }
    }

    public double findMedian() {
        if (leftMax.size() > rightMin.size()) {
            return (double) leftMax.peek();
        } else if (leftMax.size() < rightMin.size()) {
            return (double) rightMin.peek();
        } else {
            double med = (leftMax.peek() + rightMin.peek()) / 2.0;
            return med;
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */