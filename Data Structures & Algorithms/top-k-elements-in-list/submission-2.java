class Pair {
    private int key;
    private int value;
    public Pair(int key, int value) {
        this.key = key;
        this.value = value;
    }
    public int getKey() {
        return this.key;
    }
    public int getValue() {
        return this.value;
    }
}

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        PriorityQueue<Pair> queue =
            new PriorityQueue<>((x, y) -> Integer.compare(y.getValue(), x.getValue()));

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            Pair pair = new Pair(entry.getKey(), entry.getValue());
            queue.add(pair);
        }

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = queue.poll().getKey();
        }

        return result;
    }
}
