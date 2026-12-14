class Solution {
    public int[] asteroidCollision(int[] nums) {
        int n =  nums.length;
        Stack<Integer>st = new Stack<>();
        for(int a : nums){
            boolean alive = true;
            while(!st.isEmpty() && st.peek() > 0 && a < 0){
                if(st.peek() <-a){
                    st.pop();
                }
                else if(st.peek() == -a){
                    st.pop();
                    alive = false;
                    break;
                }
                else{
                    alive = false;
                    break;
                }
            }
            if(alive){
                st.push(a);
            }
        }
        int k = st.size();
        int ans[] = new int[k];
        for(int i = k - 1 ; i >= 0 ; i--){
            ans[i] = st.pop();
        }
        return ans;
    }
}