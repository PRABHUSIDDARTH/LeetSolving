class Solution {
    public int[] dailyTemperatures(int[] temperature) {
        int[] ans = new int[temperature.length];
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = 0; i < temperature.length; i++) {

            while (!st.isEmpty() && temperature[i]>temperature[st.peek()]) {

                int prev = st.pop();

                ans[prev] = i-prev;
            }

            st.push(i);
        }

        return ans;
    }
}