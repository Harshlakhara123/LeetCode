class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n = nums2.length;
        int[] nge = new int[n];
        Stack<Integer>st = new Stack<>();
        HashMap<Integer,Integer>mp = new HashMap<>();
        for(int i = n-1 ; i >= 0 ; i--){
            mp.put(nums2[i] , i);
            while(!st.isEmpty() && st.peek() <= nums2[i]){
                st.pop();
            }
            nge[i] = (st.isEmpty() == true)?-1:st.peek();
            st.push(nums2[i]);
        }
        int m = nums1.length;
        int[] ans = new int[m];
        for(int i = 0 ; i < m ; i++){
            ans[i] = nge[mp.get(nums1[i])];
        }
        return ans;
    }
}