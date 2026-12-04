class MyPair {
    private final int key;
    private final int value;

    public MyPair(int aKey, int aValue) {
        key = aKey;
        value = aValue;
    }

    public int key() {
        return key;
    }
    public int value() {
        return value;
    }

    @Override
    public String toString() {
        return "{Key : " + key + ", Value : " + value + "}";
    }
}

class Solution {
    public int[] dailyTemperatures(int[] temps) {
        int n = temps.length;
        int[] result = new int[n];
        Stack<MyPair> stack = new Stack<>();
        stack.push(new MyPair(temps[0], 0));
        for (int i = 1; i < n; i++) {
            while (!stack.empty() && stack.peek().key() < temps[i]) {
                result[stack.peek().value()] = i - stack.peek().value();
                stack.pop();
            }
            stack.push(new MyPair(temps[i], i));
        }

        while (!stack.isEmpty()) {
            result[stack.peek().value()] = 0;
            stack.pop();
        }

        return result;
    }
}
