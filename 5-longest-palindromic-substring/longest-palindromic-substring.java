class Solution {
    private boolean palindrome(String s, int l, int r) {
        while(l <= r) {
            if(s.charAt(l) != s.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
    public String longestPalindrome(String s) {
        String ans = "";
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            for(int j = s.length()-1; j >= i; j--) {
                char chh = s.charAt(j);
                if(ch == chh){
                    if(palindrome(s,i,j)) {
                        if(j - i + 1 > ans.length()) {
                            ans = s.substring(i,j+1);
                        }
                    }
                }
            }
        }
        return ans;
    }
}