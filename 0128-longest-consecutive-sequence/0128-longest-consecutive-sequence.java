class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer>st = new HashSet<>();
        int longest = 0;
        for(int x : nums){
            st.add(x);
        }
        for(int num: st){
            int count = 0;
            if(!st.contains(num-1)){
                int current = num;
                count = 1;
                while(st.contains(current+1)){
                    current++;
                    count++;
                }
                longest = Math.max(longest,count);
            }
        }
        return longest;
    }
}