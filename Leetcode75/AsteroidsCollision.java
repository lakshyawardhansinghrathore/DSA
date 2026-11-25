class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stk = new ArrayDeque<>();

        for (int val : asteroids) {
            boolean alive = true;

            while (alive && val < 0 && !stk.isEmpty() && stk.peek() > 0) {

                if (stk.peek() < -val) {
                    stk.pop();
                }
                else if (stk.peek() == -val) {
                    stk.pop();
                    alive = false;
                }
                else {
                    alive = false;
                }
            }

            if (alive) {
                stk.push(val);
            }
        }

        int[] arr = new int[stk.size()];

        int i = stk.size() - 1;
        for (int num : stk) {
            arr[i--] = num;
        }

        return arr;
    }
}