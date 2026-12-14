class Solution {
    public int largestRectangleArea(int[] nums) {
        int ans = -1;
        int n = nums.length;
        int[] nse = new int[n];
        int[] pse = new int[n];

        Stack<Integer>st = new Stack<>();
        for(int i = 0 ; i < n ; i++){
            while(!st.isEmpty() && nums[st.peek()] >= nums[i]){
                st.pop();
            }
            pse[i] = (st.isEmpty() == true)?-1:st.peek();
            st.push(i);
        }
        st.clear();
        for(int i = n-1 ; i >= 0 ; i--){
            while(!st.isEmpty() && nums[st.peek()] >= nums[i]){
                st.pop();
            }
            nse[i] = (st.isEmpty() == true)?n:st.peek();
            st.push(i);
        }
        for(int i = 0 ; i < n ; i++){
            int w = nse[i] - pse[i] - 1;
            int a = w * nums[i];
            ans = Math.max(ans,a);
        }
        return ans;
    }
}