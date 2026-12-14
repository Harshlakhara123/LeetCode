class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer>st = new Stack<>();
        int n = nums.length;
        int[] ans = new int[n];
        for(int i = 2*n - 1 ; i >= 0 ; i--){
            int x = nums[i%n];
            while(!st.isEmpty() && st.peek() <= x){
                st.pop();
            }
            if(i<n){
                ans[i] = (st.isEmpty() == true)?-1:st.peek();
            }
            st.push(x);
        }
        return ans;
    }
}