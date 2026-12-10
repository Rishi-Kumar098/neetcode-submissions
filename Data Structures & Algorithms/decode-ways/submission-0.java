class Solution {
    public int numDecodings(String s) {
        if (s == null || s.length() == 0 || s.charAt(0) == '0') {
            return 0;
        }
        
        int prev2 = 1; // Represents dp[i - 2] (empty string base case)
        int prev1 = 1; // Represents dp[i - 1] (first character is guaranteed valid)
        
        for (int i = 1; i < s.length(); i++) {
            int current = 0;
            char oneDigit = s.charAt(i);
            char tensDigit = s.charAt(i - 1);
            
            // 1. Check single-digit validity ('1' to '9')
            if (oneDigit != '0') {
                current += prev1;
            }
            
            // 2. Check two-digit validity ('10' to '26')
            if (tensDigit == '1' || (tensDigit == '2' && oneDigit <= '6')) {
                current += prev2;
            }
            
            // Shift states forward
            prev2 = prev1;
            prev1 = current;
        }
        
        return prev1;
    }
}
