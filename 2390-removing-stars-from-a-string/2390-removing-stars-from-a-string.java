class Solution {
    public String removeStars(String s) {
        Stack<Character>st = new Stack<>();
        for(char c: s.toCharArray()){
            if(c == '*'){
                st.pop();
            }
            else st.push(c);
        }
        int n = st.size();
        char[] temp = new char[n];
        for(int i = n-1 ; i >= 0 ; i--){
            temp[i] = st.peek();
            st.pop();
        }
        return new String(temp);

    }
}