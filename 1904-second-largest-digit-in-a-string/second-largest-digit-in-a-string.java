class Solution {
    public int secondHighest(String s) {
        int largest = Integer.MIN_VALUE;
        int S_largest = Integer.MIN_VALUE;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(Character.isDigit(ch)) {
                int num = ch - '0';

                if(num > largest) {
                    S_largest = largest;
                    largest = num;
                }
                else if(num > S_largest && num != largest) {
                    S_largest = num;
                }
            }
        }
        if(S_largest == Integer.MIN_VALUE) return -1;
        return S_largest;
    }
}