class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        st.push(s.charAt(0));
        for(int i = 1; i < s.length(); i++) {
            char ch = s.charAt(i);
            int val = (int) ch;
            if (!st.isEmpty() &&
                (Math.abs(ch - st.peek()) == 1 ||
                Math.abs(ch - st.peek()) == 25)) 
            {
                st.pop();
            }
            else {
                st.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char ch : st) {
            sb.append(ch);
        }
        return sb.toString();
    }
}