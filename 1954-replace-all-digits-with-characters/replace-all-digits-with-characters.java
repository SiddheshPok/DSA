class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        

        for(int i = 0; i < n; i++) {
            if(i % 2 == 0) {
                sb.append(s.charAt(i));
            }
            else {
                char ch = s.charAt(i-1);
                int digit = Character.getNumericValue(s.charAt(i));
                char next =(char) (ch + digit);
                sb.append(next);
            }
        }
        return sb.toString();
    }
}