class Solution {
    public int[] dailyTemperatures(int[] nums) {

        int[] ans = new int[nums.length];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < nums.length; i++) {

            while (!st.isEmpty() && nums[i] > nums[st.peek()]) {

                int pd = st.pop();
                ans[pd] = i - pd;
            }

            st.push(i);
        }

        return ans;
    }
}