class Solution {
    public String removeOuterParentheses(String s) {
        // StringBuilder ans = new StringBuilder();
        // int depth = 0;
        // for(char ch : s.toCharArray()) { 
        //     if(ch == '(') {
        //         if(depth > 0) {
        //             ans.append('(');
        //         }
        //         depth++;
        //     }
        //     else {
        //         depth--;
        //         if(depth > 0) {
        //             ans.append(ch);
        //         }
        //     }
        // }
        // return ans.toString();

        StringBuilder sb = new StringBuilder();
        int depth = 0;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(ch == '(') {
                if(depth > 0) {
                    sb.append('(');
                }
                depth++;
            }
            else {
                depth--;
                if(depth > 0) {
                    sb.append(ch);
                }
            }
        }
        return sb.toString();
    }
}