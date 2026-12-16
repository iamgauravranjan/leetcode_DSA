class Solution {
    public int[] dailyTemperatures(int[] nums) {

        int[] ans = new int[nums.length];
        Stack<Integer> st=new Stack<>();

        for(int i=0;i<nums.length;i++){

            if(st.isEmpty()){
                st.push(i);

            }
            while(!st.isEmpty() && nums[st.peek()]<nums[i]){

                int pd=i-st.peek();
                ans[st.pop()]=pd;
                
            }
            st.push(i);
            
        }
        return ans;
    }
}